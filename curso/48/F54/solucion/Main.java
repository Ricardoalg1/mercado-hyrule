import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        try(var db=java.sql.DriverManager.getConnection("jdbc:h2:mem:outbox");var q=db.createStatement()){
            q.execute("create table acciones(tipo varchar)");
            db.setAutoCommit(false);
            q.execute("insert into acciones values('pedido'),('evento')");
            if(args[0].equals("ok")) db.commit(); else db.rollback();
            var r=q.executeQuery("select count(*) from acciones where tipo='evento'");
            r.next();
            System.out.println(r.getInt(1));
        }
    }
}
