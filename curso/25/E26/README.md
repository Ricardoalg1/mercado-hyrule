# E26 · Tiempo límite y reintentos
Torres de vigilancia · Avanzada · 16 min · 10.36.49

Un presupuesto total incluye llamadas y pausas. El retroceso con variación aleatoria evita que todos reintenten al mismo instante.

## Ensayo guiado
int intentos = 3; // Incluye el intento inicial
int gasto = 70 * intentos + 20 * (intentos-1); // Tres llamadas y dos pausas suman 250 ms

## Encargo
Calcula cuántos intentos de duración y caben en un presupuesto x con pausas z entre intentos. Devuelve máximo dos.

Abre curso/25/E26/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E26
python3 taller.py ejecutar E26 -- 300 120 40
python3 taller.py pista E26 --nivel 1
python3 taller.py verificar E26
~~~

## Entradas y salidas
- ['300', '120', '40'] → 2
- ['119', '120', '40'] → 0
- ['240', '120', '40'] → 1
- ['280', '120', '40'] → 2

## Comprueba tu razonamiento
Quedan 300 ms. Cada intento tarda 120 ms y la pausa es 40 ms entre intentos. ¿Cuántos caben?

<details><summary>Explicación tras intentarlo</summary>

No hay pausa inicial. Para n intentos se necesitan n duraciones y solo n−1 pausas.

[Solución de referencia](solucion/Main.java)
</details>
