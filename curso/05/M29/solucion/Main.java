import java.util.*;
import org.springframework.transaction.annotation.Transactional;
public class Main {
    static class Servicio {
        @Transactional public void reemplazar() {}
        public void leer() {}
        public void consultar() {}
    }
    public static void main(String[] args) throws Exception {
        var a = Servicio.class.getMethod(args[0]).getAnnotation(Transactional.class);
        System.out.println(a != null);
    }
}
