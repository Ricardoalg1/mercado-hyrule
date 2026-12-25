import java.util.*;
public class Main {
    interface Catalogo { int leer(String clave); }
    static Map<String,Integer> tabla=Map.of("arco",40,"pan",4);
    static int doble(Catalogo c,String k){return 2*c.leer(k);}
    public static void main(String[] args) throws Exception {
        System.out.println(doble(k -> tabla.getOrDefault(k,0),args[0]));
    }
}
