import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.stream(args).filter(s -> "MAD".indexOf(s.charAt(0))>=0).count());
    }
}
