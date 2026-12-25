import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        var mapa=Map.of("A",List.of("B","C"),"B",List.of("D"),"C",List.of("D"));
        var pendientes=new ArrayDeque<String>();
        var vistos=new LinkedHashSet<String>();
        pendientes.add(args[0]);
        while(!pendientes.isEmpty()){
            String v=pendientes.pollFirst();
            if(vistos.add(v)) pendientes.addAll(mapa.getOrDefault(v,List.of()));
        }
        System.out.println(vistos);
    }
}
