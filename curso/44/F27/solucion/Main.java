import java.util.*;
import org.springframework.web.bind.annotation.*;
public class Main {
    record Cart(String item) {}
    static class Api { public void alta(String usuario,@RequestBody Cart dto,String zona){} }
    public static void main(String[] args) throws Exception {
        var a = Api.class.getMethod("alta",String.class,Cart.class,String.class).getParameters()[Integer.parseInt(args[0])].getAnnotation(RequestBody.class);
        System.out.println(a != null);
    }
}
