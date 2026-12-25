import java.util.*;
public class Main {

    record Paso(String terminal,int precio) {}
    public static void main(String[] args) throws Exception {
        var grafo=Map.of("A",List.of(new Paso("B",6),new Paso("C",2)),"C",List.of(new Paso("B",1)));
        var coste=new HashMap<String,Integer>();
        var cola=new PriorityQueue<Paso>(Comparator.comparingInt(Paso::precio));
        cola.add(new Paso("A",0));
        while(!cola.isEmpty()){
            var u=cola.poll();
            if(coste.putIfAbsent(u.terminal,u.precio)!=null) continue;
            for(var paso:grafo.getOrDefault(u.terminal,List.of())){
                cola.add(new Paso(paso.terminal,u.precio+paso.precio));
            }
        }
        System.out.println(coste.getOrDefault(args[0],-1));
    }
}
