import java.util.*;
public class Main {
    interface Cotizable {
        int precio();
        default int lote(int n) { return precio()*n; }
    }
    record Bebida(int base) implements Cotizable { public int precio() { return base+2; } }
    public static void main(String[] args) throws Exception {
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        System.out.println(((Cotizable)new Bebida(a)).lote(b));
    }
}
