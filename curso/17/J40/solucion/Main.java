import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        System.out.println((x>=0 && x<=100 ? ResponseEntity.ok() : ResponseEntity.badRequest()).build().getStatusCode().value());
    }
}
