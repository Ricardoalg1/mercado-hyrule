import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int y = Integer.parseInt(a[1]);
        System.out.println(switch(a[0]){case "tienda" -> 200; case "productos" -> y==1 ? 200 : 401; default -> 404;});
    }
}
