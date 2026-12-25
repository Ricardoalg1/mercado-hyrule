import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        var ids = new HashSet<>(List.of("73","74"));
        System.out.println(Arrays.stream(a).map(id -> ids.remove(id) ? HttpStatus.NO_CONTENT : HttpStatus.NOT_FOUND).map(e -> String.valueOf(e.value())).collect(Collectors.joining(",")));
    }
}
