package dev.sinesas.hyrule;

import org.springframework.boot.context.properties.*;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.constraints.*;
import reactor.core.publisher.Flux;
import java.util.*;

// Modelo de capacidad por segundo, no es una medición de rendimiento.
@ConfigurationProperties("feria")
@Validated
record Limites(@DefaultValue("80") @Min(1) @Max(10000) int porPuesto,
               @DefaultValue("120") @Min(1) @Max(10000) int consultas) {}

record Balance(int atendidas,int aciertos,int lecturas,int pendientes) {
    static Balance calcular(Limites limites,int demanda,int puestos,int cache) {
        if(demanda<0 || demanda>10000 || puestos<0 || puestos>30 || cache<0 || cache>100)
            throw new IllegalArgumentException();
        int reciben=Math.min(demanda,puestos*limites.porPuesto());
        int aciertos=reciben*cache/100;
        int lecturas=Math.min(reciben-aciertos,limites.consultas());
        return new Balance(aciertos+lecturas,aciertos,lecturas,demanda-aciertos-lecturas);
    }
}

@RestController
@EnableConfigurationProperties(Limites.class)
@RequestMapping("/productos/feria")
class Feria {
    private final Limites limites;
    Feria(Limites limites){this.limites=limites;}
    @GetMapping
    Balance evaluar(@RequestParam @Min(0) @Max(10000) int demanda,
                     @RequestParam @Min(0) @Max(30) int puestos,
                     @RequestParam @Min(0) @Max(100) int cache){
        return Balance.calcular(limites,demanda,puestos,cache);
    }
    // Fuente finita de práctica. El controlador sigue usando MVC.
    Flux<Balance> turnos(Flux<Integer> demanda,int puestos,int cache){
        return demanda.map(d -> evaluar(d,puestos,cache)).checkpoint("feria-kakariko");
    }
}

// Un lote por instancia. La exclusión mutua solo vale dentro de esta JVM.
sealed interface Resultado permits Recibo, Agotado {}
record Recibo(int unidades,int rupias) implements Resultado {}
record Agotado(int disponibles) implements Resultado {}
final class Lote {
    private final Producto articulo;
    private int stock;
    private final Map<UUID,Recibo> recibos=new HashMap<>();
    Lote(Producto articulo){this.articulo=articulo;stock=articulo.stock();}
    synchronized Resultado reservar(UUID id,int unidades) {
        Objects.requireNonNull(id);
        if(unidades<1)throw new IllegalArgumentException();
        Recibo anterior=recibos.get(id);
        if(anterior!=null){
            if(anterior.unidades()!=unidades)throw new IllegalArgumentException("Clave reutilizada");
            return anterior;
        }
        if(stock<unidades)return new Agotado(stock);
        var recibo=new Recibo(unidades,Math.multiplyExact(articulo.precio(),unidades));
        stock-=unidades;
        recibos.put(id,recibo);
        return recibo;
    }
}
