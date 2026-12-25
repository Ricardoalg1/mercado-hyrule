import java.util.*;
import org.springframework.http.*;
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(ProblemDetail.forStatus(Integer.parseInt(args[0])).getStatus());
    }
}
