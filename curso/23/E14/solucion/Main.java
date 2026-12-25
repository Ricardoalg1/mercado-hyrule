import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        var nodos=new TreeSet<>(List.of(20,60,80));
        System.out.println(Optional.ofNullable(nodos.ceiling(x)).orElse(nodos.first()));
    }
}
