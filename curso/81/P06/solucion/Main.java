import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        int y = Integer.parseInt(a[1]);
        record Tarifa(int valor) {}
        record Puesto(Tarifa tarifa) {}
        try(var ctx = new org.springframework.context.annotation.AnnotationConfigApplicationContext()) {
            ctx.registerBean(Tarifa.class, () -> new Tarifa(x));
            ctx.registerBean(Puesto.class);
            ctx.refresh();
            System.out.println(ctx.getBean(Puesto.class).tarifa().valor()*y);
        }
    }
}
