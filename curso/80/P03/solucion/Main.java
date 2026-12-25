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
        for(int i=0;i<2;i++) q.execute("ALTER TABLE item ADD COLUMN IF NOT EXISTS stock INT DEFAULT "+x+" NOT NULL");
        var r=q.executeQuery("SELECT stock FROM item");
        r.next();
        System.out.println(r.getInt(1));
    }
}
