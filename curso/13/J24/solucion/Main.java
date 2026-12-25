import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        System.out.println(org.springframework.boot.convert.DurationStyle.detectAndParse(a[0]).toMillis());
    }
}
