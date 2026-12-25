package dev.sinesas.hyrule;

import io.github.resilience4j.circuitbreaker.*;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.context.annotation.*;
import org.springframework.stereotype.Service;
import org.springframework.http.*;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.scheduling.annotation.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.dao.DataAccessException;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.Duration;
import java.util.*;

record Pedido(@NotNull UUID id, @Positive long producto, @Min(1) @Max(10) int unidades,
              @NotBlank @Pattern(regexp="[A-Za-z]{1,30}") String destino){}
record Trayecto(List<String> paradas, String origen){}
record Comprobante(String id,long producto,String nombre,int unidades,int total,String destino,List<String> ruta){}

@Entity
class Envio {
    @Id String id;
    long producto;
    String nombre;
    int unidades;
    int total;
    String destino;
    String ruta;
    boolean entregado;
    protected Envio(){}
    Envio(Pedido p,FilaProducto f,List<String> paradas){
        id=p.id().toString(); producto=p.producto(); nombre=f.nombre; unidades=p.unidades();
        total=Math.multiplyExact(unidades,f.precio); destino=p.destino(); ruta=String.join(",",paradas);
    }
    Comprobante documento(){return new Comprobante(id,producto,nombre,unidades,total,destino,List.of(ruta.split(",")));}
    Comprobante repetir(Pedido p){
        if(producto!=p.producto()||unidades!=p.unidades()||!destino.equals(p.destino()))
            throw new ResponseStatusException(HttpStatus.CONFLICT,"La clave pertenece a otro pedido");
        return documento();
    }
}
interface Envios extends JpaRepository<Envio,String>{
    List<Envio> findTop20ByEntregadoFalseOrderByIdAsc();
}

@Service
@Profile("caravana")
class Caja {
    @PersistenceContext EntityManager em;
    @Transactional
    public Comprobante confirmar(Pedido pedido,List<String> ruta){
        var fila=em.find(FilaProducto.class,pedido.producto(),LockModeType.PESSIMISTIC_WRITE);
        var previo=em.find(Envio.class,pedido.id().toString());
        if(previo!=null)return previo.repetir(pedido);
        if(fila==null)throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        if(fila.stock<pedido.unidades())throw new ResponseStatusException(HttpStatus.CONFLICT);
        // El descuento y la entrega pendiente se confirman en una misma transacción.
        fila.stock-=pedido.unidades();
        var envio=new Envio(pedido,fila,ruta);
        em.persist(envio);
        em.persist(new Salida(envio.id));
        return envio.documento();
    }
}

@RestController
@Profile("caravana")
@EnableScheduling
@RequestMapping("/productos/caravana")
class Caravana {
    private final CircuitBreaker circuito=CircuitBreaker.of("rutas",CircuitBreakerConfig.custom()
        .slidingWindowSize(3).minimumNumberOfCalls(3).failureRateThreshold(100)
        .waitDurationInOpenState(Duration.ofSeconds(10)).permittedNumberOfCallsInHalfOpenState(1)
        .ignoreExceptions(HttpClientErrorException.class).build());
    @GetMapping("/circuito")
    Map<String,Object> estado(){
        return Map.of("estado",circuito.getState().name(),"fallos",circuito.getMetrics().getNumberOfFailedCalls(),
            "bloqueadas",circuito.getMetrics().getNumberOfNotPermittedCalls());
    }
    private final RestClient http;
    private final StringRedisTemplate redis;
    private final Caja caja;
    private final Envios envios;
    Caravana(StringRedisTemplate redis,Caja caja,Envios envios){
        this.redis=redis; this.caja=caja; this.envios=envios;
        var factory=new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(1500); factory.setReadTimeout(3500);
        http=RestClient.builder().requestFactory(factory).build();
    }

    @GetMapping("/rutas/{destino}")
    Trayecto buscar(@PathVariable String destino){
        if(!destino.matches("[A-Za-z]{1,30}"))throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        String key="ruta:v1:"+destino;
        try{
            String dato=redis.opsForValue().get(key);
            if(dato!=null)return new Trayecto(List.of(dato.split(",")),"Redis");
        }catch(DataAccessException ignored){ /* La caché es opcional. */ }
        String[] pasos;
        try{
            pasos=circuito.executeSupplier(()->http.get().uri("http://rutas:8080/rutas/{d}",destino).retrieve().body(String[].class));
        }catch(HttpClientErrorException.NotFound e){throw new ResponseStatusException(HttpStatus.NOT_FOUND);}
        catch(CallNotPermittedException | RestClientException e){throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE);}
        if(pasos==null||pasos.length<2)throw new ResponseStatusException(HttpStatus.BAD_GATEWAY);
        try{redis.opsForValue().set(key,String.join(",",pasos),Duration.ofSeconds(60));}
        catch(DataAccessException ignored){ /* La ruta calculada sigue siendo válida. */ }
        return new Trayecto(List.of(pasos),"Neo4j");
    }

    @PostMapping("/pedidos")
    Comprobante comprar(@RequestBody @Valid Pedido p){
        var previo=envios.findById(p.id().toString());
        if(previo.isPresent())return previo.get().repetir(p);
        var ruta=buscar(p.destino());
        return caja.confirmar(p,ruta.paradas());
    }

    @Scheduled(fixedDelay=2000)
    public void publicar(){
        for(Envio envio:envios.findTop20ByEntregadoFalseOrderByIdAsc()){
            try{
                http.put().uri("http://recibos:8080/recibos/{id}",envio.id)
                    .body(envio.documento()).retrieve().toBodilessEntity();
                envio.entregado=true;envios.save(envio);
            }catch(RestClientException e){return;} // Se volverá a enviar con el mismo ID.
        }
    }
    @GetMapping("/recibos/{id}")
    ResponseEntity<Comprobante> leer(@PathVariable UUID id){
        var envio=envios.findById(id.toString()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));
        if(!envio.entregado)return ResponseEntity.accepted().build();
        try{
            return http.get().uri("http://recibos:8080/recibos/{id}",id)
                .retrieve().toEntity(Comprobante.class);
        }catch(RestClientException e){throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE);}
    }
}
