import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        System.out.println(a[0].equals("GET") || a[0].equals("POST") && !a[1].equals("-") && a[1].equals(a[2]) ? 200 : 403);
    }
}
