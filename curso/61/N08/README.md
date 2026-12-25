# N08 · Comparable y Comparator
Bosque Kolog · Intermedia · 18 min · 10.36.49

Comparable define el orden natural. Un Comparator permite elegir otra política para un mismo tipo. Integer.compare compara sin el riesgo de desbordamiento de una resta.

## Ensayo guiado
Integer.compare(2,6) // negativo

## Encargo
Define el orden natural por precio y muestra los precios en orden inverso mediante Comparator.reverseOrder().

Abre curso/61/N08/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N08
python3 taller.py ejecutar N08 -- 4 9 1
python3 taller.py pista N08 --nivel 1
python3 taller.py verificar N08
~~~

## Entradas y salidas
- ['4', '9', '1'] → [9, 4, 1]
- ['2', '2'] → [2, 2]
- [] → []

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['4', '9', '1']?

<details><summary>Explicación tras intentarlo</summary>

compareTo debe ser negativo cuando el receptor va primero. Invertir dos veces recuperaría el orden original. Comparable define el orden natural. Un Comparator permite elegir otra política para un mismo tipo. Integer.compare compara sin el riesgo de desbordamiento de una resta.

[Solución de referencia](solucion/Main.java)
</details>
