import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        var precios = new java.util.concurrent.ConcurrentHashMap<String,String>();
        for (String p:args) precios.putIfAbsent("escudo",p);
        System.out.println(precios.getOrDefault("escudo","vacío"));
    }
}
