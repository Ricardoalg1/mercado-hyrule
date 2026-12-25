import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        var precio=java.util.concurrent.CompletableFuture.supplyAsync(() -> 2*Integer.parseInt(args[0]));
        System.out.println(precio.thenApply(p -> p+3).join());
    }
}
