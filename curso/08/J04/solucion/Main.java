import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        var lista = new TreeMap<String,Integer>();
        for (String envio : a) {
            String[] par = envio.split(":");
            lista.merge(par[0], Integer.parseInt(par[1]), Integer::sum);
        }
        System.out.println(lista);
    }
}
