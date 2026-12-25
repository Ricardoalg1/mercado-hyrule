import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        System.out.println(Arrays.stream(a).collect(Collectors.groupingBy(k -> k,Collectors.counting())).values().stream().mapToLong(Long::longValue).max().orElse(0));
    }
}
