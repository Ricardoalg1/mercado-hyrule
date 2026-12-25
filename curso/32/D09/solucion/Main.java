import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int origen=3;
        Integer copia=3;
        for(String op:a){
            if(op.equals("atajo")) origen=1;
            if(op.equals("invalidar")) copia=null;
        }
        System.out.println(copia==null ? origen : copia);
    }
}
