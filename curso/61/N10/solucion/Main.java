import java.util.*;
import java.nio.file.*;
public class Main {
    public static void main(String[] args) throws Exception {
        var ruta=Files.createTempFile("caravana",".txt");
        try {
            Files.write(ruta,List.of(args));
            System.out.println(Files.readAllLines(ruta).size());
        } finally { Files.deleteIfExists(ruta); }
    }
}
