import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(java.time.LocalDate.parse(args[0]).plusDays(Long.parseLong(args[1])));
    }
}
