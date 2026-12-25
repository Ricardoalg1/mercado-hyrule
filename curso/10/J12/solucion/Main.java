import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        String nombre = a[0].equals("-") ? null : a[0];
        System.out.println(Optional.ofNullable(nombre).orElse("pendiente"));
    }
}
