import java.util.*;
import org.springframework.http.*;
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(ResponseEntity.of(Optional.ofNullable(Map.of("7","gema").get(args[0]))).getStatusCode().value());
    }
}
