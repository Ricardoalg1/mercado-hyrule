import java.util.*;
public class Main {
    interface Precio { int calcular(int base); }
    public static void main(String[] args) throws Exception {
        Precio p = args[0].equals("fruta") ? base -> Math.max(1,base-3) : base -> base+2;
        System.out.println(p.calcular(Integer.parseInt(args[1])));
    }
}
