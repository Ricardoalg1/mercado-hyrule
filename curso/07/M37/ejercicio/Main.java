import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        var cors = new org.springframework.web.cors.CorsConfiguration();
        cors.setAllowedOrigins(/* TODO */);
        System.out.println(cors.checkOrigin(args[0]) != null);
    }
}
