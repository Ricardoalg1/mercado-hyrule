import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        System.out.println(Arrays.stream(a).filter(s -> s.endsWith(":ok")).map(s -> s.split(":")[0]).distinct().toList());
    }
}
