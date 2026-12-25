import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        System.out.println(Flux.fromArray(a).map(Integer::parseInt).map(n -> Math.min(80,n)).collectList().block());
    }
}
