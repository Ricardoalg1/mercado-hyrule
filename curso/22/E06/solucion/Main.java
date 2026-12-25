import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        System.out.println(Arrays.stream(a).map(s -> s.split(":")[1]).distinct().count());
    }
}
