import java.util.*;
import jakarta.validation.Validation;
import jakarta.validation.constraints.*;
public class Main {
    record Ficha(@Min(1) @Max(10) int valor) {}
    public static void main(String[] args) throws Exception {
        try (var fabrica = Validation.buildDefaultValidatorFactory()) {
            var errores = fabrica.getValidator().validate(new Ficha(Integer.parseInt(args[0])));
            System.out.println(errores.isEmpty() ? 200 : 400);
        }
    }
}
