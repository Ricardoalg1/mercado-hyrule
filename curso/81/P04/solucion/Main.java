import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        var p=ProblemDetail.forStatusAndDetail(HttpStatusCode.valueOf(x),a[1]);
        System.out.println(p.getStatus()+"/"+p.getDetail());
    }
}
