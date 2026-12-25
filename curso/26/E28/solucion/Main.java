import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        System.out.println(Arrays.stream(a).filter("VentaConfirmada"::equals).count());
    }
}
