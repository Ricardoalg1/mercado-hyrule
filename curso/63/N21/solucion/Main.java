import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        int n=Integer.parseInt(args[0]);
        int[] formas=new int[n+2];
        formas[0]=formas[1]=1;
        for(int i=2;i<=n;i++) formas[i]=formas[i-1]+formas[i-2];
        System.out.println(formas[n]);
    }
}
