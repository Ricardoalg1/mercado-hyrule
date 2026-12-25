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
        try {
            q.executeUpdate("INSERT INTO puesto VALUES("+y+",0)");
            System.out.println(201);
        } catch(java.sql.SQLException e){
            if(!"23505".equals(e.getSQLState())) throw e;
            System.out.println(409);
        }
    }
}
