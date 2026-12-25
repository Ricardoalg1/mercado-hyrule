import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        var objetos=new TreeSet<String>();
        for(String op:a){
            if(op.startsWith("+")) objetos.add(op.substring(1));
            else objetos.remove(op.substring(1));
        }
        System.out.println(objetos);
    }
}
