import java.util.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
public class Main {
    @SpringBootApplication static class Inicio {}
    static class Tienda {}
    public static void main(String[] args) throws Exception {
        var a = (args[0].equals("Inicio")?Inicio.class:Tienda.class).getAnnotation(SpringBootApplication.class);
        System.out.println(a != null);
    }
}
