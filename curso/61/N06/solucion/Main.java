import java.util.*;
public class Main {
    enum Estado { NUEVO, LISTO, ENTREGADO }
    public static void main(String[] args) throws Exception {
        var actual=Estado.valueOf(args[0]);
        System.out.println(switch(actual){ case NUEVO -> Estado.LISTO; case LISTO, ENTREGADO -> Estado.ENTREGADO; });
    }
}
