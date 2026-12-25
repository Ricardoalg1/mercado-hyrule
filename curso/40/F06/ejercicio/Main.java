import java.util.*;
public class Main {
    record Item(String name,int price) {}
    public static void main(String[] args) throws Exception {
        System.out.println(new Item(args[0],Integer.parseInt(args[1]))./* TODO */);
    }
}
