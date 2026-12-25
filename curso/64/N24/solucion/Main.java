import java.util.*;
import java.lang.annotation.*;
public class Main {
    @Retention(RetentionPolicy.RUNTIME) @interface Oferta { int value(); }
    static class Articulos { @Oferta(10) int arco; @Oferta(5) int pan; int sal; }
    public static void main(String[] args) throws Exception {
        var etiqueta=Articulos.class.getDeclaredField(args[0]).getAnnotation(Oferta.class);
        System.out.println(etiqueta==null ? 0 : etiqueta.value());
    }
}
