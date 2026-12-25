import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        var conteo=new TreeMap<String,Integer>();
        for(String articulo:args) conteo.merge(articulo,1,Integer::sum);
        System.out.println(conteo);
    }
}
