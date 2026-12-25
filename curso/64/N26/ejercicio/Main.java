import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        long activas=Arrays.stream(args).filter("cotizar"::equals).count();
        System.out.println(/* TODO */);
    }
}
