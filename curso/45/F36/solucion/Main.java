import java.util.*;
public class Main {
    record Recibo(String item,int total) {}
    public static void main(String[] args) throws Exception {
        System.out.println(new Recibo(args[0],Integer.parseInt(args[2])));
    }
}
