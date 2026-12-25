import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        int y = Integer.parseInt(a[1]);
        System.out.println(y>=x ? 410 : a[2].startsWith("/wiki/") ? 302 : 400);
    }
}
