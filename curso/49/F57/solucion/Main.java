import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.stream(args).sorted(Comparator.comparingInt(s -> Integer.parseInt(s.substring(1,s.indexOf("__"))))).toList());
    }
}
