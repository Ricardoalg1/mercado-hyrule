import java.util.*;
public class Main {
    static int subir(int n){ return n==0 ? 0 : n+subir(n-1); }
    public static void main(String[] args) throws Exception {
        System.out.println(subir(Integer.parseInt(args[0])));
    }
}
