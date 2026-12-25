import java.util.*;
import java.util.stream.*;
import org.springframework.http.*;
import reactor.core.publisher.*;

public class Main {
    public static void main(String[] a) throws Exception {
        var beans = new org.springframework.beans.factory.support.DefaultListableBeanFactory();
        if (!a[0].equals("auto")) beans.registerSingleton("local", a[0]);
        if (beans.getBeanNamesForType(String.class).length == 0)
            beans.registerSingleton("base", "Hyrule");
        System.out.println(beans.getBean(String.class));
    }
}
