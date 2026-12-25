import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        var flujo=Mono.error(new IllegalStateException("Sin stock"));
        try { flujo.checkpoint(a[0]).block(); }
        catch(RuntimeException e) {
            System.out.println(Arrays.stream(e.getSuppressed()).anyMatch(t -> t.getMessage().contains(a[0])));
        }
    }
}
