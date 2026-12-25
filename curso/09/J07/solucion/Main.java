import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        System.out.println(org.springframework.util.ClassUtils.isPresent(a[0], Main.class.getClassLoader()));
    }
}
