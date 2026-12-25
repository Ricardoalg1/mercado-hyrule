import java.util.*;
public class Main {
    static class Precios { static int total(int p,int n){return p*n;} }
    static class Pedidos { static String guardar(int n){ return "pedido-"+n; } }
    public static void main(String[] args) throws Exception {
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        System.out.println(Pedidos.guardar(Precios.total(a,b)));
    }
}
