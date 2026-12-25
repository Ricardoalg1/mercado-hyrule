import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(args[0].equals("/health") || (args[0].startsWith("/api/") && Boolean.parseBoolean(args[1])));
    }
}
