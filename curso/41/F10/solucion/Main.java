import java.util.*;
public class Main {
    record Precios(int valor) {}
    static class Mercado {
        final Precios precio;
        Mercado(Precios precio){ this.precio=precio; }
    }
    public static void main(String[] args) throws Exception {
        int a = Integer.parseInt(args[0]);
        System.out.println(new Mercado(new Precios(a)).precio.valor());
    }
}
