import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        int c = Integer.parseInt(args[2]);
        System.out.println(Optional.of(b).filter(n -> n >= c).map(n -> a*c).orElse(-1));
    }
}
