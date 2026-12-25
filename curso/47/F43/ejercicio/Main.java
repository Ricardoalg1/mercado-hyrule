import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.stream(args).mapToInt(Integer::parseInt).sorted().toArray()[/* TODO */] <= 200);
    }
}
