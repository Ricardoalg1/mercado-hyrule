import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        var db = java.sql.DriverManager.getConnection("jdbc:h2:mem:aldea");
        var q = db.createStatement();
        q.execute("CREATE TABLE puesto(id INT PRIMARY KEY, stock INT)");
        q.executeUpdate("INSERT INTO puesto VALUES(73,"+x+")");
        // TODO Abre una segunda conexión a la misma base H2 en memoria mientras sigue viva la primera e imprime el stock de 73.
        throw new UnsupportedOperationException("Pendiente");
    }
}
