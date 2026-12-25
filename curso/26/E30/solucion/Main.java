import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        var activas=new HashSet<String>();
        for(int i=1;i<a.length;i++){
            String id=a[i].substring(1);
            if(a[i].startsWith("+")){if(x>0 && activas.add(id))x--;}
            else if(activas.remove(id))x++;
        }
        System.out.println(x);
    }
}
