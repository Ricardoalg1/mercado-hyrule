import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        var ids=new HashSet<String>();
        var grupos=new TreeMap<String,Integer>();
        for(String dato:a){
            var p=dato.split(":");
            if(ids.add(p[0])) grupos.merge(p[1],1,Integer::sum);
        }
        System.out.println(grupos);
    }
}
