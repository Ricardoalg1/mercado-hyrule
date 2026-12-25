import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        System.out.println(switch(a[0]+"/"+a[1]) {case "ID/cliente" -> "sesión"; case "ACCESS/api" -> "consulta"; default -> "rechazo";});
    }
}
