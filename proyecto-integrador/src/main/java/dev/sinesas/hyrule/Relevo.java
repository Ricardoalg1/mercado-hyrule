package dev.sinesas.hyrule;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.*;
import org.springframework.context.annotation.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.core.Queue;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.config.TopicBuilder;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.amqp.AmqpRejectAndDontRequeueException;
import java.util.*;
import java.util.concurrent.TimeUnit;

@Entity
class Salida {
    @Id String id;
    boolean publicada;
    int preparaciones;
    int repeticiones;
    Integer particion;
    Long posicion;
    protected Salida(){}
    Salida(String id){this.id=id;}
}
interface Salidas extends JpaRepository<Salida,String>{
    List<Salida> findTop20ByPublicadaFalseOrderByIdAsc();
    @Transactional @Modifying @org.springframework.data.jpa.repository.Query("update Salida s set s.publicada=true where s.id=?1")
    void confirmar(String id);
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @org.springframework.data.jpa.repository.Query("select s from Salida s where s.id=?1")
    Optional<Salida> tomar(String id);
}

@RestController
@Profile("caravana")
@RequestMapping("/productos/caravana")
class Relevo {
    private final KafkaTemplate<String,String> kafka;
    private final Salidas salidas;
    private final Envios envios;
    private final ObjectMapper json;
    Relevo(KafkaTemplate<String,String> kafka, Salidas salidas, Envios envios,ObjectMapper json){
        this.kafka=kafka; this.salidas=salidas; this.envios=envios; this.json=json;
    }
    @Bean NewTopic ventas(){return TopicBuilder.name("ventas.v1").partitions(2).replicas(1).build();}
    @Bean Queue tareas(){return new Queue("caravana.preparar",true);}

    // El descuento y Salida se guardan juntos. El envío externo se hace fuera del bloqueo.
    @Scheduled(fixedDelay=1500)
    public void publicarVentas(){
        for(var s:salidas.findTop20ByPublicadaFalseOrderByIdAsc()){
            try{
                var venta=envios.findById(s.id).orElseThrow().documento();
                kafka.send("ventas.v1",s.id,json.writeValueAsString(venta)).get(8,TimeUnit.SECONDS);
                salidas.confirmar(s.id);
            }catch(InterruptedException e){Thread.currentThread().interrupt();return;}
            catch(Exception e){
                org.slf4j.LoggerFactory.getLogger(Relevo.class).warn("Venta pendiente de publicación: {}", e.getClass().getSimpleName());
                return;
            }
        }
    }

    @RabbitListener(queues="caravana.preparar")
    @Transactional
    public void preparar(String mensaje){
        String[] campos=mensaje.split(":");
        if(campos.length!=3)throw new AmqpRejectAndDontRequeueException("Formato desconocido");
        var s=salidas.tomar(campos[0]).orElseThrow(()->new AmqpRejectAndDontRequeueException("Pedido inexistente"));
        if(s.preparaciones!=0){s.repeticiones++;return;}
        try{
            s.particion=Integer.valueOf(campos[1]);s.posicion=Long.valueOf(campos[2]);
        }catch(NumberFormatException e){throw new AmqpRejectAndDontRequeueException("Posición inválida");}
        s.preparaciones=1;
    }

    record Estado(boolean kafka,int preparaciones,int repeticiones,Integer particion,Long posicion,boolean recibo){}
    @GetMapping("/seguimiento/{id}")
    ResponseEntity<Estado> ver(@PathVariable UUID id){
        return ResponseEntity.of(salidas.findById(id.toString()).map(s->new Estado(
            s.publicada,s.preparaciones,s.repeticiones,s.particion,s.posicion,envios.findById(s.id).orElseThrow().entregado)));
    }
}
