import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        int[] precios=Arrays.stream(args).mapToInt(Integer::parseInt).toArray();
        for(int i=1;i<precios.length;i++){
            int clave=precios[i], j=i-1;
            while(j>=0 && precios[j]>clave){
                precios[j+1]=precios[j];
                j--;
            }
            precios[j+1]=clave;
        }
        System.out.println(Arrays.toString(precios));
    }
}
