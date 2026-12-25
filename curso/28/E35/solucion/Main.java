import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        int y = Integer.parseInt(a[1]);
        System.out.println(Arrays.stream(a).skip(2L+x).mapToInt(Integer::parseInt).filter(t -> t>y).count());
    }
}
