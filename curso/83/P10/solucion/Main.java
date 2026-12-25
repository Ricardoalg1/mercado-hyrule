import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        for(int i=0;i<a.length;i++){
            if(!a[i].equals("ok")){System.out.println(i+1); return;}
        }
        System.out.println("publicar");
    }
}
