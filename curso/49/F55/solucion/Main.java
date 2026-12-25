import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        int precio=Integer.parseInt(args[0]), n=Integer.parseInt(args[1]), salida=Integer.parseInt(args[2]);
        try {
            org.junit.jupiter.api.Assertions.assertEquals(precio*n,salida);
            System.out.println("pasa");
        } catch(AssertionError ex){ System.out.println("falla"); }
    }
}
