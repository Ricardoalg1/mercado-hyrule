import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        int y = Integer.parseInt(a[1]);
        System.out.println(x==0 ? "reiniciar" : y==0 ? "retirar" : "servir");
    }
}
