import java.util.*;
import java.util.stream.*;

public class Main {
    sealed interface Resultado permits Venta, Cancelada {}
    record Venta(int unidades) implements Resultado {}
    record Cancelada() implements Resultado {}
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        Resultado r = a[1].equals("si") ? new Venta(x) : new Cancelada();
        // TODO Devuelve las unidades de la venta o cero si la operación se canceló. Usa switch exhaustivo sin default.
        throw new UnsupportedOperationException("Pendiente");
    }
}
