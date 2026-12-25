import java.util.*;
import jakarta.persistence.*;
public class Main {
    /* TODO */ static class Fila { @Id Long id; @Version Long version; }
    record DTO(Long id) {}
    public static void main(String[] args) throws Exception {
        var a = (args[0].equals("Fila") ? Fila.class : DTO.class).getAnnotation(Entity.class);
        System.out.println(a != null);
    }
}
