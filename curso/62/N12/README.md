# N12 · Big O y búsqueda binaria
Santuario de Lanayru · Intermedia · 20 min · 10.36.49

Cada comparación descarta aproximadamente la mitad de un intervalo ordenado. El tiempo es O(log n) y el espacio extra O(1). Si los datos no están ordenados, una búsqueda lineal evita ordenar una colección para una sola consulta.

## Ensayo guiado
En [1,3,7], buscar 1 compara primero 3 y luego 1. Pasa de tres candidatos a uno.

## Encargo
Busca el primer argumento entre los enteros ordenados restantes. Devuelve el índice desde cero o -1.

Abre curso/62/N12/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N12
python3 taller.py ejecutar N12 -- 5 2 4 5 8
python3 taller.py pista N12 --nivel 1
python3 taller.py verificar N12
~~~

## Entradas y salidas
- ['5', '2', '4', '5', '8'] → 2
- ['1'] → -1
- ['2', '2'] → 0
- ['9', '1', '3'] → -1

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['5', '2', '4', '5', '8']?

<details><summary>Explicación tras intentarlo</summary>

Mueve los límites más allá del centro para garantizar que el intervalo se reduzca. Cada comparación descarta aproximadamente la mitad de un intervalo ordenado. El tiempo es O(log n) y el espacio extra O(1). Si los datos no están ordenados, una búsqueda lineal evita ordenar una colección para una sola consulta.

[Solución de referencia](solucion/Main.java)
</details>
