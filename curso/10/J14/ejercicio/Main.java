import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        var origen = new org.springframework.core.env.SimpleCommandLinePropertySource(a);
        // TODO Lee catalogo.nombre de los argumentos --clave=valor de Spring o usa Kakariko si falta.
        throw new UnsupportedOperationException("Pendiente");
    }
}
