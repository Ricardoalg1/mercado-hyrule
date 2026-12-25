import java.util.*;
public class Main {
    static class Precios { static int cotizar(int p,int n){ return p*n; } }
    public static void main(String[] args) throws Exception {
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        System.out.println(Precios.cotizar(a,b));
    }
}
