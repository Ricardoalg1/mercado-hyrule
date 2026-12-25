import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        int stock = 0;
        for (String argumento : args) {
            int caja = Integer.parseInt(argumento);
            /* TODO */
            stock += caja;
        }
        System.out.println(stock);
    }
}
