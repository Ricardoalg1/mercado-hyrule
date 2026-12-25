import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        int saldo=0;
        var traza=new ArrayList<Integer>();
        for(String dato:args){
            saldo+=Integer.parseInt(dato);
            traza.add(saldo);
        }
        System.out.println(traza);
    }
}
