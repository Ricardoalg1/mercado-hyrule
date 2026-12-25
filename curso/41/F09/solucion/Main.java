import java.util.*;
import org.springframework.web.bind.annotation.*;
public class Main {
    static class Rutas { public String aldea(@PathVariable("id") int id){ return "Aldea "+id; } }
    public static void main(String[] args) throws Exception {
        var a = Rutas.class.getMethod("aldea",int.class).getParameters()[0].getAnnotation(PathVariable.class);
        System.out.println(a != null && a.value().equals(args[0]));
    }
}
