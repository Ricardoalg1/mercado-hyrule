import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int y = Integer.parseInt(a[1]);
        System.out.println(a[0].equals("leer") || a[0].equals("reservar") && y==1);
    }
}
