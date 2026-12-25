import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        var eventos=new ArrayList<Object>();
        org.springframework.context.ApplicationEventPublisher bus=eventos::add;
        for(String id:args) /* TODO */
        System.out.println(eventos);
    }
}
