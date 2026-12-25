import java.util.*;
public class Main {
    interface Archivo { Optional<String> findById(Long id); }
    static Archivo archivo = id -> Optional.ofNullable(Map.of(7L,"Trifuerza").get(id));
    public static void main(String[] args) throws Exception {
        System.out.println(archivo.findById(Long.valueOf(args[0])).orElse("ausente"));
    }
}
