import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        System.out.println(a[1].equals(a[0]) || a[1].startsWith(a[0] + "."));
    }
}
