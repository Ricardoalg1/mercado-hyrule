import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        System.out.println(IntStream.range(1,a.length).mapToObj(i -> a[i-1]+">"+a[i]).toList());
    }
}
