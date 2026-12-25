import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(args[0].equals("GET") || (args[0].equals("POST") && args.length==3 && args[1].equals(args[2])));
    }
}
