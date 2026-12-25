import java.util.*;
public class Main {
    record Ficha(int stock) {
        Ficha { if (stock < 0) throw new IllegalArgumentException(); }
    }
    public static void main(String[] args) throws Exception {
        try { System.out.println(new Ficha(Integer.parseInt(args[0])).stock()); }
        catch (IllegalArgumentException e) { System.out.println("inválido"); }
    }
}
