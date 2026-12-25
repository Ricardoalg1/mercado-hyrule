import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        int y = Integer.parseInt(a[1]);
        int z = Integer.parseInt(a[2]);
        record Producto(int stock,int precio){ int cotizar(int n){ return n*precio; } }
        var p = new Producto(x,y);
        p.cotizar(z);
        System.out.println(p.cotizar(z) + "/" + p.stock());
    }
}
