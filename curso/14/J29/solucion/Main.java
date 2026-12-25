import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        int y = Integer.parseInt(a[1]);
        int z = Integer.parseInt(a[2]);
        record Linea(int unidades, int precio) {}
        var recibo = new Linea(x,y);
        y = z;
        System.out.println(recibo.unidades()*recibo.precio());
    }
}
