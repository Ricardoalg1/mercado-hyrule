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
        // TODO Inserta un segundo puesto de ID y en H2 y muestra 409 si se duplicó la clave primaria o 201 al crearlo.
        throw new UnsupportedOperationException("Pendiente");
    }
}
