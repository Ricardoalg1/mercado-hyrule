import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        System.out.println(a[0]+"="+(Set.of("token","clave").contains(a[0].toLowerCase(Locale.ROOT)) ? "***" : a[1]));
    }
}
