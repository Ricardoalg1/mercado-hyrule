import java.util.*;
import org.springframework.security.oauth2.jwt.Jwt;
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(Jwt.withTokenValue("demo").header("alg","demo").audience(List.of(args)).build().getAudience().contains("mercado"));
    }
}
