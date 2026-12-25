import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int mejor=0;
        for(int i=1;i<a.length;i++) if(Integer.parseInt(a[i])<Integer.parseInt(a[mejor])) mejor=i;
        System.out.println(mejor);
    }
}
