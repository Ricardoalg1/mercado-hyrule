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
        q.execute("CREATE TABLE venta(pueblo INT REFERENCES aldea(id))");
        try {
            q.executeUpdate("INSERT INTO venta VALUES("+x+")");
            System.out.println("ok");
        } catch(java.sql.SQLException e) {
            if(!"23506".equals(e.getSQLState())) throw e;
            System.out.println("sin-aldea");
        }
    }
}
