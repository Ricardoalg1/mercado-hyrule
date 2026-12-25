import java.util.*;
public class Main {
    static int curar(int vida,int cura){ return Math.min(10,vida+cura); }
    public static void main(String[] args) throws Exception {
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        System.out.println(curar(a,b));
    }
}
