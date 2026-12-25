import java.util.*;
import org.springframework.transaction.event.*;
public class Main {
    static class Ventas { @TransactionalEventListener public void venta(String pedido){} }
    public static void main(String[] args) throws Exception {
        var a = Ventas.class.getMethod("venta",String.class).getAnnotation(TransactionalEventListener.class);
        System.out.println(a!=null && a.phase().name().equals(args[0]));
    }
}
