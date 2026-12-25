import java.util.*;
public class Main {
    record Lote(String nombre,String cantidad) {}
    public static void main(String[] args) throws Exception {
        System.out.println(new Lote(args[0],args[1])./* TODO */(new Lote(args[2],args[3])));
    }
}
