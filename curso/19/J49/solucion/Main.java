import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        System.out.println(Arrays.stream(a,0,a.length-1).mapToInt(Integer::parseInt).sum()-Integer.parseInt(a[a.length-1]));
    }
}
