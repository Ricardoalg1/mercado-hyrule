import java.util.*;
public class Main {
    static int envio(int importe){ return importe>=50 ? 0 : 5; }
    public static void main(String[] args) throws Exception {
        System.out.println(envio(Integer.parseInt(args[0])));
    }
}
