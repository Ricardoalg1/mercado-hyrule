import java.util.*;
import jakarta.persistence.*;
public class Main {
    @Entity static class Pedido { /* TODO */ UUID id; @Version Long version; String item; }
    public static void main(String[] args) throws Exception {
        var a = Pedido.class.getDeclaredField(args[0]).getAnnotation(Id.class);
        System.out.println(a != null);
    }
}
