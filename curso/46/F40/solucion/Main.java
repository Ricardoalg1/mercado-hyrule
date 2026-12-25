import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(Optional.of(args[0]).filter(args[1]::equals).isPresent());
    }
}
