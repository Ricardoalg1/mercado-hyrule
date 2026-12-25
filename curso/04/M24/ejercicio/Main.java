import java.util.*;
import org.springframework.http.*;
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println((Boolean.parseBoolean(args[0]) ? ResponseEntity./* TODO */ : ResponseEntity.notFound()).build().getStatusCode().value());
    }
}
