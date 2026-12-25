import java.util.*;
public class Main {
    abstract static class Articulo {
        abstract int precio();
    }
    static class Bebida extends Articulo {
        int base;
        Bebida(int base){ this.base=base; }
        int precio(){ return base+2; }
    }
    public static void main(String[] args) throws Exception {
        int a = Integer.parseInt(args[0]);
        System.out.println(((Articulo)new Bebida(a)).precio());
    }
}
