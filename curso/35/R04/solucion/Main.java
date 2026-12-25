import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        var pendientes=new LinkedHashSet<String>();
        for(String evento:a){
            String id=evento.substring(1);
            if(evento.startsWith("+"))pendientes.add(id);
            else pendientes.remove(id);
        }
        System.out.println(pendientes);
    }
}
