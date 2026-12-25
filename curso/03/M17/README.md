# M17 · Mercancía disponible
Hatelia · Intermedia · 14 min · 10.36.49

Un predicado responde sí o no para cada producto. El filtro genera una vista y conserva las fichas agotadas en el almacén para una futura reposición.

## Ensayo guiado
datos.stream().filter(n -> n%2 == 0) // conserva pares

## Encargo
Lista las existencias estrictamente positivas en el orden de entrada.

Abre curso/03/M17/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M17
python3 taller.py ejecutar M17 -- 2 0
python3 taller.py pista M17 --nivel 1
python3 taller.py verificar M17
~~~

## Entradas y salidas
- ['2', '0'] → [2]
- ['0', '0'] → []
- ['3', '0', '1'] → [3, 1]

## Comprueba tu razonamiento
Muestra solo las existencias positivas.

<details><summary>Explicación tras intentarlo</summary>

El predicado conserva cada elemento que devuelve true. El filtro deja fuera las fichas con cero unidades sin borrarlas. Siguen disponibles para una futura reposición.

[Solución de referencia](solucion/Main.java)
</details>
