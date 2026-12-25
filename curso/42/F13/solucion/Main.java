import java.util.*;
public class Main {
    static class Bolsa {
        private int saldo;
        Bolsa(int n){ if(n<0) throw new IllegalArgumentException(); saldo=n; }
        void pagar(int n){ if(n<=0 || n>saldo) throw new IllegalArgumentException(); saldo-=n; }
    }
    public static void main(String[] args) throws Exception {
        int saldo=Integer.parseInt(args[0]);
        Bolsa a=new Bolsa(saldo), b=new Bolsa(saldo);
        a.pagar(1);
        System.out.println(b.saldo);
    }
}
