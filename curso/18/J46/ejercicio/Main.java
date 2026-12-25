import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        var pase=org.springframework.security.oauth2.jwt.Jwt.withTokenValue("demo").header("alg","RS256").claim("scope", String.join(" ",a)).build();
        // TODO Convierte ámbitos de un JWT de aula en autoridades de Spring y comprueba SCOPE_bazar. Imprime 200 o 403.
        throw new UnsupportedOperationException("Pendiente");
    }
}
