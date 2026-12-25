import java.util.*;
public class Main {
    record Nodo(int id,Nodo izq,Nodo der) {}
    static boolean contiene(Nodo n,int x){
        if(n==null) return false;
        if(n.id==x) return true;
        return contiene(x<n.id ? n.izq : n.der,x);
    }
    public static void main(String[] args) throws Exception {
        var raiz=new Nodo(5,new Nodo(2,null,null),new Nodo(9,null,null));
        System.out.println(contiene(raiz,Integer.parseInt(args[0])));
    }
}
