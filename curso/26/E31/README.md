# E31 · Lotes y flujos
Red de aldeas · Avanzada · 17 min · 10.36.49

Un lote recalcula el cierre diario. Un flujo actualiza una vista en tiempo casi real. La hora del evento puede preceder a su llegada.

## Ensayo guiado
var ventas = new HashMap<String,Integer>(); // Un importe por ID de venta
ventas.putIfAbsent("e8",14); // Primer evento suma 14
ventas.putIfAbsent("e8",14); // La repetición deja el total en 14

## Encargo
Suma ventas únicas por ID, conservando el primer importe. Cada entrada es id:rupias.

Abre curso/26/E31/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E31
python3 taller.py ejecutar E31 -- A:16 B:16 A:16
python3 taller.py pista E31 --nivel 1
python3 taller.py verificar E31
~~~

## Entradas y salidas
- ['A:16', 'B:16', 'A:16'] → 32
- ['X:4', 'X:5'] → 4
- [] → 0
- ['C:9'] → 9

## Comprueba tu razonamiento
Una venta de ayer llega hoy. ¿Qué permite corregir la ventana correcta?

<details><summary>Explicación tras intentarlo</summary>

El cierre debe ser reproducible al reproducir el flujo. Un segundo mensaje no sustituye la primera operación.

[Solución de referencia](solucion/Main.java)
</details>
