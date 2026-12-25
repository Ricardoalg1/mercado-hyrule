import java.util.*;
import org.springframework.web.bind.annotation.*;
public class Main {
    @RestController
    static class Api {
        @PostMapping("/api/quotes")
        public String cotizar(){ return "ok"; }
    }
    public static void main(String[] args) throws Exception {
        var a = Api.class.getMethod("cotizar").getAnnotation(PostMapping.class);
        System.out.println(a != null && Arrays.asList(a.value()).contains(args[0]));
    }
}
