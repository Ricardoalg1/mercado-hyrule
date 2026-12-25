# J06 · Duplicados del mensajero
Kakariko · Intermedia · 14 min · 10.36.49

Una petición puede terminar antes de que llegue la respuesta al cliente. Una clave de idempotencia relaciona el reintento con la operación original.

## Ensayo guiado
var vistos = new HashSet<String>(); // Todavía no llegó ningún aviso
boolean nuevo = vistos.add("lago-7"); // true, genera una alerta
boolean repetido = vistos.add("lago-7"); // false, no repite el envío

## Encargo
Cada argumento es la clave de una reserva de un frasco. Devuelve stock restante con diez iniciales y hasta diez claves distintas.

Abre curso/08/J06/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J06
python3 taller.py ejecutar J06 -- A A B
python3 taller.py pista J06 --nivel 1
python3 taller.py verificar J06
~~~

## Entradas y salidas
- ['A', 'A', 'B'] → 8
- ['R', 'R', 'R'] → 9
- [] → 10
- ['A', 'B', 'C', 'D'] → 6

## Comprueba tu razonamiento
Se vuelve a enviar la reserva de dos elixires con la misma clave. ¿Qué devuelve Lote?

<details><summary>Explicación tras intentarlo</summary>

Una clave única identifica una única venta. El conjunto recuerda claves durante la ejecución, pero se pierde al reiniciar.

[Solución de referencia](solucion/Main.java)
</details>
