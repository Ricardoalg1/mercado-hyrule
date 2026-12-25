import java.util.*;
public class Main {
    record Precio(int valor) implements Comparable<Precio> {
        public int compareTo(Precio otro){ return Integer.compare(valor,otro.valor); }
    }
    public static void main(String[] args) throws Exception {
        var orden=Arrays.stream(args).map(Integer::valueOf).map(Precio::new).sorted(Comparator.reverseOrder()).map(Precio::valor).toList();
        System.out.println(orden);
    }
}
