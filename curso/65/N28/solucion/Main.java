import java.util.*;
public class Main {
    interface Catalogo { int precio(); }
    public static void main(String[] args) throws Exception {
        int p=Integer.parseInt(args[0]);
        var catalogo=org.mockito.Mockito.mock(Catalogo.class);
        org.mockito.Mockito.when(catalogo.precio()).thenReturn(p);
        int total=2*catalogo.precio();
        org.junit.jupiter.api.Assertions.assertEquals(2*p,total);
        System.out.println(total);
    }
}
