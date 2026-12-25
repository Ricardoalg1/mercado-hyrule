import java.util.*;
public class Main {
    record Fila(Long id) {}
    interface Repo extends org.springframework.data.repository.CrudRepository<Fila, /* TODO */> {}
    public static void main(String[] args) throws Exception {
        System.out.println(org.springframework.core.ResolvableType.forClass(Repo.class).getInterfaces()[0].getGeneric(1).resolve().getSimpleName().equals(args[0]));
    }
}
