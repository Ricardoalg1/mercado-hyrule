import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        System.out.println(Arrays.stream(a).map(t -> t.split(":")[0]).distinct().count());
    }
}
