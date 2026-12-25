import java.util.*;
public class Main {
    record Nodo(String valor,Nodo siguiente) {}
    public static void main(String[] args) throws Exception {
        Nodo inicio=null;
        for(String nombre:args) inicio=new Nodo(nombre,inicio);
        var salida=new ArrayList<String>();
        for(Nodo n=inicio;n!=null;n=n.siguiente()) salida.add(n.valor());
        System.out.println(salida);
    }
}
