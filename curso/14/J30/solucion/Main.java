import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        var mapa = Map.of("A", List.of("B","C"), "B", List.of("A"), "C", List.of("B","D"), "D", List.<String>of());
        var vistas = new HashSet<>(mapa.get(a[0]));
        for(String vecina : mapa.get(a[0])) vistas.addAll(mapa.get(vecina));
        vistas.remove(a[0]);
        System.out.println(vistas.size());
    }
}
