import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(Optional.ofNullable(Map.of("1","leche","2","manzana").get(args[0])).orElse("ausente"));
    }
}
