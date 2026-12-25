# F48 · Mensajes del puesto
Observatorio de Akkala · Intermedia · 15 min · 10.36.49

Una cola absorbe picos. Si siempre entra más de lo que se procesa, el retraso crece sin límite.

## Ensayo guiado
Math.max(0,7-4) // crece en 3 por segundo

## Encargo
Calcula el atraso tras c segundos con a entradas y b salidas por segundo. La cola comienza vacía.

Abre curso/47/F48/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F48
python3 taller.py ejecutar F48 -- 30 25 10
python3 taller.py pista F48 --nivel 1
python3 taller.py verificar F48
~~~

## Entradas y salidas
- ['30', '25', '10'] → 50
- ['4', '8', '3'] → 0
- ['1', '0', '8'] → 8

## Comprueba tu razonamiento
Si la cola empieza vacía, ¿cuántos eventos quedan pendientes?

<details><summary>Explicación tras intentarlo</summary>

Si se procesa más de lo que llega la cola permanece vacía. La diferencia es de cinco por segundo. Reintentar sin límite empeora la acumulación.

[Solución de referencia](solucion/Main.java)
</details>
