import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        var ids=Arrays.stream(a).skip(1).map(Integer::valueOf).collect(Collectors.toSet());
        while(ids.contains(x+1))x++;
        System.out.println(x);
    }
}
