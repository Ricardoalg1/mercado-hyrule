import java.util.*;
public class Main {
    static class Bolsa { /* TODO */ int saldo; public String nombre; long id; }
    public static void main(String[] args) throws Exception {
        System.out.println(java.lang.reflect.Modifier.isPrivate(Bolsa.class.getDeclaredField(args[0]).getModifiers()));
    }
}
