import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        System.out.println(x>0 && x<=65535 ? "http://127.0.0.1:"+x+"/tienda/index.html" : "invalido");
    }
}
