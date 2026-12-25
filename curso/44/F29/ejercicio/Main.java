import java.util.*;
import org.springframework.http.*;
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(args[0].equals("7") ? 200 : new org.springframework.web.server.ResponseStatusException(HttpStatus./* TODO */).getStatusCode().value());
    }
}
