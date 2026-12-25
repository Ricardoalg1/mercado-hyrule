import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        for(int i=1;i<a.length;i++){
            int importe=Integer.parseInt(a[i]);
            if(importe<=x)x-=importe;
        }
        System.out.println(x);
    }
}
