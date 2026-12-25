import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        try(var db=java.sql.DriverManager.getConnection("jdbc:h2:mem:pedido");
            var stmt=db.createStatement()){
            stmt.execute("create table pedidos(id int primary key)");
            int conflictos=0;
            for(String id:args) try { stmt.execute("insert into pedidos values("+Integer.parseInt(id)+")"); }
            catch(java.sql.SQLException ex){ if ("23505".equals(ex.getSQLState())) conflictos++; else throw ex; }
            System.out.println(conflictos);
        }
    }
}
