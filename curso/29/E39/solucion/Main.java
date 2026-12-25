import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        System.out.println(Arrays.stream(a).map(Integer::valueOf).distinct().sorted(Comparator.reverseOrder()).limit(3).toList());
    }
}
