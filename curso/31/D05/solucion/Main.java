import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        System.out.println(x==1 ? Math.min(1,a.length-2) : a.length-2);
    }
}
