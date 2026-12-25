import java.util.*;
import org.springframework.web.bind.annotation.*;
public class Main {
    @RestController static class Puesto {}
    static class Entidad {}
    public static void main(String[] args) throws Exception {
        var a = (args[0].equals("puesto") ? Puesto.class : Entidad.class).getAnnotation(RestController.class);
        System.out.println(a != null);
    }
}
