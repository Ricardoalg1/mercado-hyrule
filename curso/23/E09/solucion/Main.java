import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        int y = Integer.parseInt(a[1]);
        int z = Integer.parseInt(a[2]);
        System.out.println(x>=y && z==1 ? (x-y)+"/1" : x+"/0");
    }
}
