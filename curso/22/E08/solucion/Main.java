import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        System.out.println(a[0].equals("publico") ? "/assets/"+a[1]+"?v="+a[2] : "no-store");
    }
}
