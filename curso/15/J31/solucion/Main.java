import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        System.out.println(a.length == 0 ? "vacío" : org.springframework.web.util.HtmlUtils.htmlEscape(a[0]));
    }
}
