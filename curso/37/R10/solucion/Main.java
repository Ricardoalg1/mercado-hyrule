import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int fallos=0;
        for(String evento:a){
            fallos=evento.equals("ok") ? 0 : fallos+1;
            if(fallos==3) break;
        }
        System.out.println(fallos==3 ? "OPEN" : "CLOSED");
    }
}
