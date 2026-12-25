import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        var cors = new org.springframework.web.cors.CorsConfiguration();
        cors.setAllowedOrigins(List.of("http://127.0.0.1:4200"));
        System.out.println(cors.checkOrigin(args[0]) != null);
    }
}
