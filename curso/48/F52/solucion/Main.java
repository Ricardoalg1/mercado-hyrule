import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(args[0].equals("health") || (args[0].equals("metrics") && args[1].equals("ADMIN")));
    }
}
