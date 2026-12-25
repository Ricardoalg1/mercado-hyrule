import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        int y = Integer.parseInt(a[1]);
        int atendidas=Math.min(x,80*y);
        int pendientes=x-atendidas;
        org.junit.jupiter.api.Assertions.assertEquals(x,atendidas+pendientes);
        System.out.println(pendientes);
    }
}
