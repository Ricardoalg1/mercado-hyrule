import java.util.*;
import org.springframework.http.*;
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(ResponseEntity.created(java.net.URI.create("/productos/"+args[0])).build().getHeaders().getLocation());
    }
}
