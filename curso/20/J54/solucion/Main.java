import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        Hooks.onOperatorDebug();
        try { System.out.println(Mono.just(a[0]).block()); }
        finally { Hooks.resetOnOperatorDebug(); }
    }
}
