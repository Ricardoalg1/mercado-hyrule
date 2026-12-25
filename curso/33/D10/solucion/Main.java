import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        int y = Integer.parseInt(a[1]);
        record Documento(int unidades,int total) {}
        System.out.println(new com.fasterxml.jackson.databind.ObjectMapper().writeValueAsString(new Documento(x,x*y)));
    }
}
