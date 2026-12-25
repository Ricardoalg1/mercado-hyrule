import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        var db=java.sql.DriverManager.getConnection("jdbc:h2:mem:academia;MODE=PostgreSQL");
        var q=db.createStatement();
        q.execute("CREATE TABLE ventas(aldea VARCHAR, rupias INT)");
        q.execute("INSERT INTO ventas VALUES('K',10),('K',6),('T',9),('O''Neil',2)");
        // TODO Consulta la suma de rupias de una aldea por nombre con PreparedStatement. Devuelve cero si no hay ventas.
        throw new UnsupportedOperationException("Pendiente");
    }
}
