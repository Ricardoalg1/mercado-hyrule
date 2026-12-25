import java.util.*;
import org.springframework.context.annotation.Bean;
public class Main {
    static class Config {
        /* TODO */ public Integer precio(){return 4;}
        public Integer base(){return 2;}
        public Integer tasa(){return 1;}
    }
    public static void main(String[] args) throws Exception {
        var a = Config.class.getMethod(args[0]).getAnnotation(Bean.class);
        System.out.println(a != null);
    }
}
