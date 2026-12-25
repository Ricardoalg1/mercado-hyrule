import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.stream(args).map(Integer::valueOf).filter(n -> n > 0).toList());
    }
}
