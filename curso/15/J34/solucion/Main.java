import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        for(int i=1;i<a.length;i++) {
            int v=Integer.parseInt(a[i]);
            if(v>x+1){ System.out.println("recargar"); return; }
            x=Math.max(x,v);
        }
        System.out.println(x);
    }
}
