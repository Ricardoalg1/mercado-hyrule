import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        long activas=Arrays.stream(args).filter("cotizar"::equals).count();
        System.out.println(args.length==0 ? 0 : activas*100/args.length);
    }
}
