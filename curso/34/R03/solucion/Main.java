import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int y = Integer.parseInt(a[1]);
        var h=new org.springframework.http.HttpHeaders();
        if(y==1) h.set("X-Puesto",a[0]);
        System.out.println(Objects.toString(h.getFirst("X-Puesto"),"ausente"));
    }
}
