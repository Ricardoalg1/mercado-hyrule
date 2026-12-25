# E02 · Latencia y caudal
La ruta del escudo · Avanzada · 15 min · 10.36.49

El caudal mide operaciones completadas por segundo. En estado estable, la concurrencia media es la tasa de llegada multiplicada por la duración media en segundos.

## Ensayo guiado
double duracion = 80 / 1000.0; // Convierte 80 ms a 0,08 segundos
double activos = 50 * duracion; // A 50 solicitudes por segundo hay 4 en curso en promedio

## Encargo
Calcula concurrencia media para tasa x por segundo y duración y en ms. Imprime el decimal.

Abre curso/21/E02/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E02
python3 taller.py ejecutar E02 -- 200 50
python3 taller.py pista E02 --nivel 1
python3 taller.py verificar E02
~~~

## Entradas y salidas
- ['200', '50'] → 10.0
- ['10', '150'] → 1.5
- ['0', '22'] → 0.0
- ['10', '200'] → 2.0

## Comprueba tu razonamiento
200 consultas por segundo duran 50 ms de media. ¿Cuántas hay en curso en promedio?

<details><summary>Explicación tras intentarlo</summary>

La ley de Little requiere unidades coherentes y un flujo estable. Divide milisegundos por mil usando decimales.

[Solución de referencia](solucion/Main.java)
</details>
