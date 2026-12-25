import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        System.out.println(10 - new HashSet<>(List.of(a)).size());
    }
}
