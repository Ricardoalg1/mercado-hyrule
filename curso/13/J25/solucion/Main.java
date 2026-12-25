import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        System.out.println(Arrays.stream(a).filter(nombre -> !org.springframework.util.ClassUtils.isPresent(nombre, Main.class.getClassLoader())).findFirst().orElse("listo"));
    }
}
