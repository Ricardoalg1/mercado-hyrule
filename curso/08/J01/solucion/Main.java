import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        record Venta(List<String> lineas) {}
        var carrito = new ArrayList<>(Arrays.asList(a));
        var recibo = new Venta(List.copyOf(carrito));
        carrito.clear();
        System.out.println(recibo.lineas());
    }
}
