import java.util.*;
import org.springframework.web.bind.annotation.*;
public class Main {
    @RestController
    static class Api {
        @GetMapping("/productos")
        public String lista(){ return "ok"; }
    }
    public static void main(String[] args) throws Exception {
        var a = Api.class.getMethod("lista").getAnnotation(GetMapping.class);
        System.out.println(a != null && Arrays.asList(a.value()).contains(args[0]));
    }
}
