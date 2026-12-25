import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        System.out.println(x < 300 && (a[1].equals("dev.hyrule") || a[1].startsWith("dev.hyrule.")) ? "DEBUG" : "INFO");
    }
}
