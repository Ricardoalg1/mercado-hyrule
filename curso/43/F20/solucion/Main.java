import java.util.*;
public class Main {
    static java.util.function.IntUnaryOperator festival = n -> n-n/10;
    public static void main(String[] args) throws Exception {
        int a = Integer.parseInt(args[0]);
        System.out.println(festival.applyAsInt(a));
    }
}
