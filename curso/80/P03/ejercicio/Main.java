import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        var db=java.sql.DriverManager.getConnection("jdbc:h2:mem:academia;MODE=PostgreSQL");
        var q=db.createStatement();
        q.execute("CREATE TABLE item(id INT PRIMARY KEY)");
        q.execute("INSERT INTO item VALUES(1)");
        // TODO Añade la columna stock INT NOT NULL con valor predeterminado x. Ejecuta la misma migración dos veces con IF NOT EXISTS y lee el stock del artículo existente.
        throw new UnsupportedOperationException("Pendiente");
    }
}
