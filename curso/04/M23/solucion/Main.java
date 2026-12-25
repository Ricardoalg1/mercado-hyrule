import java.util.*;
import org.springframework.web.bind.annotation.*;
public class Main {
    @RestController
    static class Api {
        @PutMapping("/productos/{id}")
        public String reemplazar(){ return "ok"; }
    }
    public static void main(String[] args) throws Exception {
        var a = Api.class.getMethod("reemplazar").getAnnotation(PutMapping.class);
        System.out.println(a != null && Arrays.asList(a.value()).contains(args[0]));
    }
}
