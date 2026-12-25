import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        var contador=new java.util.concurrent.atomic.AtomicInteger();
        var flujo=Flux.range(1,10).doOnNext(n -> contador.incrementAndGet());
        // TODO Solicita x valores (1 a 10) de un Flux de diez con demanda inicial cero en StepVerifier. Cancela después y muestra la cantidad recibida.
        throw new UnsupportedOperationException("Pendiente");
    }
}
