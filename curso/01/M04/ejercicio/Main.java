import java.util.*;
public class Main {
    record Producto(Long id) {}
    public static void main(String[] args) throws Exception {
        var inventario = new ArrayList</* TODO */>();
        for (String id : args) inventario.add(new Producto(Long.parseLong(id)));
        System.out.println(inventario.size());
    }
}
