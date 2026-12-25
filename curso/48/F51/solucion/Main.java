import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        var registro=new io.micrometer.core.instrument.simple.SimpleMeterRegistry();
        var contador=registro.counter("pedidos");
        for(String estado:args) if(estado.equals("ok")) contador.increment();
        System.out.println((int)contador.count());
    }
}
