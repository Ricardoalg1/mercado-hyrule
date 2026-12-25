import java.util.*;
public class Main {
    interface Catalogo { int precio(String nombre); }
    static Catalogo catalogo = nombre -> Map.of("manzana",7,"pera",5).getOrDefault(nombre,0);
    public static void main(String[] args) throws Exception {
        System.out.println(catalogo.precio(args[0]));
    }
}
