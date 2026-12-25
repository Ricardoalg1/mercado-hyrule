import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        Set<String> vistos=new HashSet<>();
        for(String k:args) vistos.add(k);
        System.out.println(vistos.size());
    }
}
