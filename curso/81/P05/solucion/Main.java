import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        var paths=Map.of("/productos", Map.of("get","200","post","201"));
        System.out.println(paths.getOrDefault(a[0], Map.of()).getOrDefault(a[1].toLowerCase(Locale.ROOT),"ausente"));
    }
}
