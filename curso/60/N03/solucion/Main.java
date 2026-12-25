import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        int[][] salas={{7,4},{3,9}};
        int fila=Integer.parseInt(args[0]), columna=Integer.parseInt(args[1]);
        System.out.println(salas[fila][columna]);
    }
}
