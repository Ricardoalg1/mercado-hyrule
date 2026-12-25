import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        var repo=Map.of(73,"escudo",1,"leche");
        System.out.println(Mono.justOrEmpty(repo.get(x)).defaultIfEmpty("ausente").block());
    }
}
