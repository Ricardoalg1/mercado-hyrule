import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        var cache=new ArrayDeque<Object>();
        for(String item:args){
            cache.add(new Object());
            if(cache.size()>2) cache.removeFirst();
        }
        System.out.println(cache.size());
    }
}
