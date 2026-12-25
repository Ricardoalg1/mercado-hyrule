import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        var pase=org.springframework.security.oauth2.jwt.Jwt.withTokenValue("demo").header("alg","RS256").claim("scope", String.join(" ",a)).build();
        var conversor = new org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter();
        boolean valido=conversor.convert(pase).stream().anyMatch(p -> p.getAuthority().equals("SCOPE_bazar"));
        System.out.println(valido ? 200 : 403);
    }
}
