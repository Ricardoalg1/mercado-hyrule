import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        int y = Integer.parseInt(a[1]);
        record Tarifa(int valor) {}
        record Puesto(Tarifa tarifa) {}
        // TODO Registra la tarifa y el puesto en el contexto Spring, actualízalo y calcula tarifa x por y unidades usando el bean Puesto.
        throw new UnsupportedOperationException("Pendiente");
    }
}
