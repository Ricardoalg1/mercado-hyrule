import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        System.out.println(Stream.generate(UUID::randomUUID).limit(x).distinct().count());
    }
}
