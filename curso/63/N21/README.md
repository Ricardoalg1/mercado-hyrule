# N21 · Programación dinámica
Minas de Eldin · Intermedia · 16 min · 10.36.49

Si dos decisiones reutilizan el mismo subproblema, guarda los resultados pequeños en una tabla. Contar caminos con pasos de uno o dos usa O(n) tiempo y espacio. Dos variables bastan si solo necesitas el último resultado.

## Ensayo guiado
Para tres escalones existen 1+1+1, 1+2 y 2+1.

## Encargo
Cuenta formas de subir de cero a n escalones con pasos de 1 o 2. Admite n de 0 a 40.

Abre curso/63/N21/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N21
python3 taller.py ejecutar N21 -- 4
python3 taller.py pista N21 --nivel 1
python3 taller.py verificar N21
~~~

## Entradas y salidas
- ['4'] → 5
- ['0'] → 1
- ['1'] → 1
- ['7'] → 21

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['4']?

<details><summary>Explicación tras intentarlo</summary>

Todo camino termina en un salto de uno o en uno de dos. Las dos categorías no se solapan. Si dos decisiones reutilizan el mismo subproblema, guarda los resultados pequeños en una tabla. Contar caminos con pasos de uno o dos usa O(n) tiempo y espacio. Dos variables bastan si solo necesitas el último resultado.

[Solución de referencia](solucion/Main.java)
</details>
