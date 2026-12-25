import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        var ids=new HashSet<String>();
        int total=0;
        for(String id:args) if(ids.add(id)) total+=60;
        System.out.println(ids.size()+" "+total);
    }
}
