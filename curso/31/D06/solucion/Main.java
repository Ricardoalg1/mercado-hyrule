import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        boolean existe=false;
        for(String op:a) existe=op.equals("MERGE");
        System.out.println(existe ? 1 : 0);
    }
}
