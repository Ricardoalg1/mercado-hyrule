import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.stream(args).skip(1).filter(args[0]::equals).count());
    }
}
