import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        var flujo=Mono.error(new IllegalStateException("Sin stock"));
        // TODO Añade al flujo un checkpoint cuyo nombre venga en a[0]. Provoca el error y muestra si alguna excepción suprimida contiene la etiqueta.
        throw new UnsupportedOperationException("Pendiente");
    }
}
