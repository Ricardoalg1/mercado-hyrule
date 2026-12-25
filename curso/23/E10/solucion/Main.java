import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int y = Integer.parseInt(a[1]);
        int z = Integer.parseInt(a[2]);
        System.out.println(Arrays.stream(a).skip(3).map(s -> s.split(":")).filter(p -> p[0].equals(a[0])).mapToInt(p -> Integer.parseInt(p[1])).filter(n -> n>=y && n<=z).count());
    }
}
