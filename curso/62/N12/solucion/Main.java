import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        int clave=Integer.parseInt(args[0]);
        int[] v=Arrays.stream(args).skip(1).mapToInt(Integer::parseInt).toArray();
        int izq=0, der=v.length-1;
        while(izq<=der){
            int centro=izq+(der-izq)/2;
            if(v[centro]==clave){System.out.println(centro);return;}
            if(v[centro]<clave) izq=centro+1;
            else der=centro-1;
        }
        System.out.println(-1);
    }
}
