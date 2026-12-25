# P12 · Trazas de la caravana
Torre de Hatelia · Avanzada · 17 min · 10.36.49

Una traza agrupa operaciones de una misma solicitud. Cada span identifica un tramo y su duración. En ramas concurrentes domina la más larga porque el siguiente paso espera a todas. Una suma de duraciones puede contar el mismo tiempo dos veces.

## Ensayo guiado
Si el gateway tarda 6 ms y sus ramas tardan 5 y 8, el cierre ocurre a los 14 ms.

## Encargo
Calcula duración total de la puerta x seguida de dos ramas simultáneas y y z en milisegundos.

Abre curso/83/P12/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar P12
python3 taller.py ejecutar P12 -- 5 20 10
python3 taller.py pista P12 --nivel 1
python3 taller.py verificar P12
~~~

## Entradas y salidas
- ['5', '20', '10'] → 25
- ['0', '7', '8'] → 8
- ['2', '0', '0'] → 2
- ['3', '8', '8'] → 11

## Comprueba tu razonamiento
Dos ramas paralelas tardan 10 y 20 ms. ¿Cuánto espera la unión?

<details><summary>Explicación tras intentarlo</summary>

Suma el tramo serial una vez y añade la duración de la rama más lenta.

[Solución de referencia](solucion/Main.java)
</details>
