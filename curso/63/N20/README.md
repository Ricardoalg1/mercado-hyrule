# N20 · Dijkstra y caminos ponderados
Minas de Eldin · Intermedia · 25 min · 10.36.49

La cola de prioridad saca el destino de menor coste provisional. Relajar un enlace significa actualizar su destino cuando el nuevo coste es menor. Con pesos negativos esta garantía deja de valer.

## Ensayo guiado
S→T cuesta 8. S→U cuesta 2 y U→T 3. La cola extrae U, luego T con 5 y descarta 8.

## Encargo
Desde A calcula el coste mínimo al destino dado. Usa -1 si no tiene ruta.

Abre curso/63/N20/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N20
python3 taller.py ejecutar N20 -- B
python3 taller.py pista N20 --nivel 1
python3 taller.py verificar N20
~~~

## Entradas y salidas
- ['B'] → 3
- ['C'] → 2
- ['A'] → 0
- ['Z'] → -1

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['B']?

<details><summary>Explicación tras intentarlo</summary>

El coste acumulado incluye el camino recorrido y la nueva arista. La primera extracción fija el mínimo de ese nodo. La cola de prioridad saca el destino de menor coste provisional. Relajar un enlace significa actualizar su destino cuando el nuevo coste es menor. Con pesos negativos esta garantía deja de valer.

[Solución de referencia](solucion/Main.java)
</details>
