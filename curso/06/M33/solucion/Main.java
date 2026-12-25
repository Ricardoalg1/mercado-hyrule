import java.util.*;
import org.springframework.security.authentication.*;
public class Main {
    public static void main(String[] args) throws Exception {
        AuthenticationManager gestor = solicitud -> {
            if (!solicitud.getName().equals("Link")) throw new BadCredentialsException("rechazado");
            return UsernamePasswordAuthenticationToken.authenticated("Link", null, List.of());
        };
        try {
            var pase = gestor.authenticate(UsernamePasswordAuthenticationToken.unauthenticated(args[0],null));
            System.out.println(pase.isAuthenticated() ? 200 : 401);
        } catch (BadCredentialsException e) { System.out.println(401); }
    }
}
