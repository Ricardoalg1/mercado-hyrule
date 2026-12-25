import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        var eventos=new ArrayList<Object>();
        org.springframework.context.ApplicationEventPublisher bus=eventos::add;
        for(String id:args) bus.publishEvent(id);
        System.out.println(eventos);
    }
}
