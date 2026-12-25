# E40 · Chat de la caravana
Consejo de Hyrule · Avanzada · 16 min · 10.36.49

Un canal WebSocket activo no garantiza entrega durante cortes. Un registro duradero con secuencia por conversación permite reanudar y deduplicar mensajes.

## Ensayo guiado
int leido = 16, recibido = 18; // Falta un mensaje
int pedir = leido + 1; // Recupera desde el 17
boolean hueco = recibido > pedir; // true, espera el mensaje pendiente antes de mostrar el 18

## Encargo
A partir del último mensaje confirmado x y una secuencia desordenada de IDs recibidos, devuelve el último ID contiguo confirmado.

Abre curso/29/E40/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E40
python3 taller.py ejecutar E40 -- 41 42 42 43
python3 taller.py pista E40 --nivel 1
python3 taller.py verificar E40
~~~

## Entradas y salidas
- ['41', '42', '42', '43'] → 43
- ['41', '43'] → 41
- ['41', '43', '42'] → 43
- ['9', '10', '12'] → 10

## Comprueba tu razonamiento
El viajero confirmó el mensaje 41 antes del corte. ¿Desde dónde solicita el historial pendiente?

<details><summary>Explicación tras intentarlo</summary>

Conserva los mensajes adelantados en memoria. Solo avanza cuando tengas el siguiente ID, así no saltas un hueco.

[Solución de referencia](solucion/Main.java)
</details>
