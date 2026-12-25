import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        System.out.println(Arrays.stream(a).parallel().mapToInt(Integer::parseInt).filter(t -> t/60 == x/60).count());
    }
}
