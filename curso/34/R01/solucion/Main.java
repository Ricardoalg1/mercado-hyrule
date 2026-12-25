import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        System.out.println(a[0].startsWith("/tienda/") || a[0].startsWith("/productos/") ? "mercado" : "404");
    }
}
