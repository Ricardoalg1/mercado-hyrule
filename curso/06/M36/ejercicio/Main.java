import java.util.*;
import org.springframework.http.*;
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println((args[0].equals("pase") ? CacheControl./* TODO */ : CacheControl.noCache()).getHeaderValue());
    }
}
