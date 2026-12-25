import java.util.*;
public class Main {
    static class Bolsa {
        private int saldo;
        Bolsa(int n){ if(n<0) throw new IllegalArgumentException(); saldo=n; }
        void pagar(int n){ if(n<=0 || n>saldo) throw new IllegalArgumentException(); saldo-=n; }
    }
    public static void main(String[] args) throws Exception {
        try {
            var bolsa=new Bolsa(Integer.parseInt(args[0]));
            if(args.length>1) bolsa.pagar(Integer.parseInt(args[1]));
            System.out.println(bolsa.saldo);
        } catch(IllegalArgumentException e){ System.out.println("error"); }
    }
}
