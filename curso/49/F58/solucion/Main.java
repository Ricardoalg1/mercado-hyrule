import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(List.of("compile","test","package","verify","install","deploy").indexOf(args[0])>=3);
    }
}
