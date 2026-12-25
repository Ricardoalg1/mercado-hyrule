import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        var datos=new TreeMap<String,String>();
        for(String fila:a){ String[] p=fila.split(":"); datos.put(p[0],p[1]); }
        System.out.println(datos);
    }
}
