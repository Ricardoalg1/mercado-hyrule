import java.util.*;
public class Main {
    interface Catalogo { int precio(String nombre); }
    record Precios(Catalogo catalogo){ int cotizar(int n){ return n*catalogo.precio("arco"); } }
    public static void main(String[] args) throws Exception {
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        System.out.println(new Precios(articulo -> a).cotizar(b));
    }
}
