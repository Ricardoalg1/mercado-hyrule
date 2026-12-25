import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        var r = ResponseEntity.status(HttpStatus.SEE_OTHER).location(java.net.URI.create("/productos/"+x)).build();
        System.out.println(r.getStatusCode().value()+" "+r.getHeaders().getLocation());
    }
}
