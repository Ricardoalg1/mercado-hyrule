import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        int y = Integer.parseInt(a[1]);
        int z = Integer.parseInt(a[2]);
        record Producto(int stock,int precio){ int cotizar(int n){ return n*precio; } }
        var p = new Producto(x,y);
        // TODO Cotiza dos veces y muestra el segundo total y el stock original separados por /. Argumentos: stock, precio, unidades.
        throw new UnsupportedOperationException("Pendiente");
    }
}
