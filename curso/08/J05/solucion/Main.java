import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        var disponible = new java.util.concurrent.atomic.AtomicBoolean(true);
        var ventas = new java.util.concurrent.atomic.AtomicInteger();
        try (var grupo = java.util.concurrent.Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < x; i++) grupo.submit(() -> {
                if (disponible.compareAndSet(true, false)) ventas.incrementAndGet();
            });
        }
        System.out.println(ventas.get());
    }
}
