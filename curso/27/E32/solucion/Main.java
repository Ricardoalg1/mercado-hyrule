import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int y = Integer.parseInt(a[1]);
        int z = Integer.parseInt(a[2]);
        System.out.println(a[0].equals("mercado") && y<z ? 200 : 401);
    }
}
