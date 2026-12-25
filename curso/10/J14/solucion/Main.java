import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        var origen = new org.springframework.core.env.SimpleCommandLinePropertySource(a);
        System.out.println(origen.containsProperty("catalogo.nombre") ? origen.getProperty("catalogo.nombre") : "Kakariko");
    }
}
