import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        int a = Integer.parseInt(args[0]), b = Integer.parseInt(args[1]);
        try { System.out.println(Math.multiplyExact(a,b)); }
        catch (ArithmeticException ex) { System.out.println("desborde"); }
    }
}
