import java.util.*;
public class Main {
    static class Bolsa {
        private int saldo;
        Bolsa(int n){ if(n<0) throw new IllegalArgumentException(); saldo=n; }
        void pagar(int n){ if(n<=0 || n>saldo) throw new IllegalArgumentException(); saldo-=n; }
    }
    record Lote(int unidades) {}
    public static void main(String[] args) throws Exception {
        var bolsa=new Bolsa(Integer.parseInt(args[0]));
        var lote=new Lote(Integer.parseInt(args[1]));
        bolsa.pagar(lote.unidades()*40);
        System.out.println(bolsa.saldo);
    }
}
