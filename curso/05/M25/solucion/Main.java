import java.util.*;
import org.springframework.boot.context.properties.*;
public class Main {
    @ConfigurationProperties(prefix="catalogo") record Ajustes(String nombre) {}
    public static void main(String[] args) throws Exception {
        var a = Ajustes.class.getAnnotation(ConfigurationProperties.class);
        System.out.println(a != null && a.prefix().equals(args[0]));
    }
}
