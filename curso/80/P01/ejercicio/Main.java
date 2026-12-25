import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        var db=java.sql.DriverManager.getConnection("jdbc:h2:mem:academia;MODE=PostgreSQL");
        var q=db.createStatement();
        q.execute("CREATE TABLE aldea(id INT PRIMARY KEY)");
        q.executeUpdate("INSERT INTO aldea VALUES(1),(2)");
        // TODO Crea la tabla venta con columna pueblo que referencia aldea(id). Inserta x como pueblo. Imprime ok si existe y sin-aldea si falla la referencia.
        throw new UnsupportedOperationException("Pendiente");
    }
}
