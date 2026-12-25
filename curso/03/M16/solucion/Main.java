import java.util.*;
public class Main {
    interface Repositorio { int precio(String id); }
    record Puesto(Repositorio repo) { int valor(String id){ return repo.precio(id); } }
    public static void main(String[] args) throws Exception {
        System.out.println(new Puesto(item -> item.equals("arco") ? 40 : 8).valor(args[0]));
    }
}
