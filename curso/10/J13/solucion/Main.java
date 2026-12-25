import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        System.out.println(Runtime.Version.parse(a[0]).feature() >= Integer.parseInt(a[1]));
    }
}
