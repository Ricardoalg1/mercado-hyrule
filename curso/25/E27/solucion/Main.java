import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        var tiempos=Arrays.stream(a).mapToInt(Integer::parseInt).sorted().toArray();
        System.out.println(tiempos[(int)Math.ceil(0.95*tiempos.length)-1]);
    }
}
