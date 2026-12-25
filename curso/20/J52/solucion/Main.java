import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        var contador=new java.util.concurrent.atomic.AtomicInteger();
        var flujo=Flux.range(1,10).doOnNext(n -> contador.incrementAndGet());
        reactor.test.StepVerifier.create(flujo,0).thenRequest(x).expectNextCount(x).thenCancel().verify(java.time.Duration.ofSeconds(2));
        System.out.println(contador.get());
    }
}
