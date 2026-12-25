import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int turno=List.of(a).indexOf("ok");
        System.out.println(turno<0 ? "pendiente" : String.valueOf(turno+1));
    }
}
