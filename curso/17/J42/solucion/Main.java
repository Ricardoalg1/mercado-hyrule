import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int y = Integer.parseInt(a[1]);
        System.out.println((!"si".equals(a[0]) ? HttpStatus.UNAUTHORIZED : y<0 || y>100 ? HttpStatus.BAD_REQUEST : HttpStatus.OK).value());
    }
}
