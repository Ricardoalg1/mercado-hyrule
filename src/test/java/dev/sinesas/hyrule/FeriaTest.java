package dev.sinesas.hyrule;

import org.junit.jupiter.api.Test;
import java.util.*;
import java.util.concurrent.*;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;
import static org.junit.jupiter.api.Assertions.*;

class FeriaTest {
    final Feria feria=new Feria(new Limites(80,120));
    @Test void cuello(){
        assertEquals(new Balance(120,0,120,120),feria.evaluar(240,3,0));
        assertEquals(new Balance(240,120,120,0),feria.evaluar(240,3,50));
        assertEquals(new Balance(160,80,80,80),feria.evaluar(240,2,50));
    }
    @Test void conserva(){
        for(int n=0;n<500;n++) for(int c=0;c<=100;c+=5){
            var b=feria.evaluar(n,4,c);
            assertEquals(n,b.atendidas()+b.pendientes());
            assertTrue(b.lecturas()<=120 && b.atendidas()<=320);
        }
    }
    @Test void demanda(){
        StepVerifier.create(feria.turnos(Flux.just(240,60),3,50),0)
            .thenRequest(1).expectNext(new Balance(240,120,120,0))
            .thenRequest(1).expectNext(new Balance(60,30,30,0)).verifyComplete();
    }
    @Test void fallo(){
        StepVerifier.create(feria.turnos(Flux.just(-1),3,50))
            .expectError(IllegalArgumentException.class).verify();
    }
    @Test void ultimoEscudo() throws Exception {
        var lote=new Lote(new Producto(73L,"Escudo",30,1));
        try(var executor=Executors.newVirtualThreadPerTaskExecutor()){
            var compras=new ArrayList<Future<Resultado>>();
            for(int i=0;i<100;i++)compras.add(executor.submit(()->lote.reservar(UUID.randomUUID(),1)));
            int confirmadas=0;
            for(var compra:compras)confirmadas+=switch(compra.get(5,TimeUnit.SECONDS)){
                case Recibo r -> r.unidades();
                case Agotado a -> 0;
            };
            assertEquals(1,confirmadas);
        }
    }
    @Test void duplicado(){
        var lote=new Lote(new Producto(74L,"Elixir",16,3));
        var id=UUID.randomUUID();
        assertEquals(new Recibo(2,32),lote.reservar(id,2));
        assertEquals(new Recibo(2,32),lote.reservar(id,2));
        assertThrows(IllegalArgumentException.class,()->lote.reservar(id,1));
        assertEquals(new Recibo(1,16),lote.reservar(UUID.randomUUID(),1));
    }
}
