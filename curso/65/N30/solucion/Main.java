import java.util.*;
public class Main {
    /** Convierte el tiempo del viaje.
     * @param minutos duración no negativa en minutos
     * @return duración en segundos
     */
    static long segundos(long minutos){ return Math.multiplyExact(minutos,60); }
    public static void main(String[] args) throws Exception {
        System.out.println(segundos(Long.parseLong(args[0])));
    }
}
