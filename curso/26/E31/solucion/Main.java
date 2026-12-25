import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        var ventas=new HashMap<String,Integer>();
        for(String dato:a){String[] p=dato.split(":"); ventas.putIfAbsent(p[0],Integer.valueOf(p[1]));}
        System.out.println(ventas.values().stream().mapToInt(Integer::intValue).sum());
    }
}
