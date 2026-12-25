import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        var beans = new org.springframework.beans.factory.support.DefaultListableBeanFactory();
        if (!a[0].equals("auto")) beans.registerSingleton("local", a[0]);
        // TODO Registra un proveedor predeterminado con nombre Hyrule solo cuando no exista uno personalizado. Imprime el proveedor efectivo.
        throw new UnsupportedOperationException("Pendiente");
    }
}
