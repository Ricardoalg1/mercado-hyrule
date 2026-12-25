import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        var fila=new ArrayDeque<String>(Arrays.asList(args).subList(1,args.length));
        System.out.println(args[0].equals("pila") ? fila.pollLast() : fila.pollFirst());
    }
}
