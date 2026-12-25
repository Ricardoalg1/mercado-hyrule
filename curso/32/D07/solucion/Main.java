import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        var vistos=new HashSet<String>();
        System.out.println(Arrays.stream(a).map(k -> vistos.add(k) ? "grafo" : "cache").collect(Collectors.joining(",")));
    }
}
