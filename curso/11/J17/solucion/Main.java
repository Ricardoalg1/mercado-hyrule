import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        var fichas = new HashMap<Integer,String>();
        for (String precio : a) fichas.put(73, precio);
        System.out.println(fichas.size()+"/"+fichas.get(73));
    }
}
