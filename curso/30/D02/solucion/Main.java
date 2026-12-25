import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        System.out.println(a.length>0 && Arrays.stream(a).allMatch("healthy"::equals));
    }
}
