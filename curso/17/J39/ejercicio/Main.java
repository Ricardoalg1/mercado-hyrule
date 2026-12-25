import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        int y = Integer.parseInt(a[1]);
        int atendidas=Math.min(x,80*y);
        // TODO Calcula pendientes para demanda x y puestos y de 80. Usa JUnit para afirmar que atendidas y pendientes conservan toda la demanda.
        throw new UnsupportedOperationException("Pendiente");
    }
}
