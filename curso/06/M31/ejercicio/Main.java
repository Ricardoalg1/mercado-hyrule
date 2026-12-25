import java.util.*;
import org.springframework.security.config.http.SessionCreationPolicy;
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(args[0].equals("api") ? SessionCreationPolicy./* TODO */ : SessionCreationPolicy.IF_REQUIRED);
    }
}
