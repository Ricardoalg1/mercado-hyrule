import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        System.out.println(a.length>=4 && "BEGIN".equals(a[0]) && "COMMIT".equals(a[a.length-1]) && List.of(a).containsAll(List.of("stock","recibo")));
    }
}
