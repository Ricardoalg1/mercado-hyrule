import java.util.*;
import org.springframework.boot.context.properties.*;
public class Main {
    record Ajustes(String nombre) {}
    @EnableConfigurationProperties(Ajustes.class) static class Inicio {}
    public static void main(String[] args) throws Exception {
        var a = Inicio.class.getAnnotation(EnableConfigurationProperties.class);
        System.out.println(a != null && Arrays.stream(a.value()).anyMatch(t -> t.getSimpleName().equals(args[0])));
    }
}
