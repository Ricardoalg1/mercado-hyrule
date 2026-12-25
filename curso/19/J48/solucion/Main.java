import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        System.out.println(a[0].matches(".+@sha256:[a-f0-9]{64}"));
    }
}
