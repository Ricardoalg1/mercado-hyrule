import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        int total=0;
        for(String n:args) { total+=Integer.parseInt(n); }
        System.out.println(total);
    }
}
