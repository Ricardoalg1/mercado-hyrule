import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        java.util.function.IntUnaryOperator aplicar = args[0].equals("feria") ? p -> p-p/4 : p -> p;
        System.out.println(aplicar.applyAsInt(Integer.parseInt(args[1])));
    }
}
