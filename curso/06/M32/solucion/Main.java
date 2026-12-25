import java.util.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.stream(args).map(SimpleGrantedAuthority::new).anyMatch(x -> x.getAuthority().equals("SCOPE_bazar")));
    }
}
