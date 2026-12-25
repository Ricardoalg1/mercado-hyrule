import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(java.time.Instant.ofEpochSecond(Long.parseLong(args[0])).plusSeconds(600).getEpochSecond());
    }
}
