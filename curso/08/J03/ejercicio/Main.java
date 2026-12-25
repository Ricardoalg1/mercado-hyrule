import java.util.*;
import java.util.stream.*;

public class Main {
    record Bebida(String nombre) {}
    static <T> void copiar(List<? extends T> src, List<? super T> dst) { dst.addAll(src); }
    public static void main(String[] a) throws Exception {
        var origen = Arrays.stream(a).map(Bebida::new).toList();
        List<Object> destino = new ArrayList<>();
        destino.add("Manzana");
        // TODO Copia las bebidas desde una lista de Bebida a un destino de objetos sin borrar el alimento. Imprime el tamaño total.
        throw new UnsupportedOperationException("Pendiente");
    }
}
