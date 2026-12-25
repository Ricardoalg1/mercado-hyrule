import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        int x = Integer.parseInt(a[0]);
        int y = Integer.parseInt(a[1]);
        var db = java.sql.DriverManager.getConnection("jdbc:h2:mem:aldea");
        var q = db.createStatement();
        q.execute("CREATE TABLE puesto(id INT PRIMARY KEY, stock INT)");
        q.executeUpdate("INSERT INTO puesto VALUES(73,"+x+")");
        // TODO Crea un índice único de stock en el laboratorio H2. Inserta otra fila con stock y. Responde duplicado si SQLState es 23505 o creado.
        throw new UnsupportedOperationException("Pendiente");
    }
}
