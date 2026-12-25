# N18 · Grafos con BFS
Minas de Eldin · Intermedia · 20 min · 10.36.49

Las listas de adyacencia asocian cada lugar con sus salidas. Usa una cola para explorar por distancia. Marcar visitados evita repetir destinos compartidos. Tiempo O(V+E) para V lugares y E caminos.

## Ensayo guiado
Con S→X,Y y X→W se visita S,X,Y,W.

## Encargo
Visita desde la aldea indicada. Inserta vecinos al final en el orden del mapa y retira según BFS.

Abre curso/63/N18/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N18
python3 taller.py ejecutar N18 -- A
python3 taller.py pista N18 --nivel 1
python3 taller.py verificar N18
~~~

## Entradas y salidas
- ['A'] → [A, B, C, D]
- ['B'] → [B, D]
- ['D'] → [D]
- ['Z'] → [Z]

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['A']?

<details><summary>Explicación tras intentarlo</summary>

Piensa si debe salir el destino más antiguo o el último agregado. Las listas de adyacencia asocian cada lugar con sus salidas. Usa una cola para explorar por distancia. Marcar visitados evita repetir destinos compartidos. Tiempo O(V+E) para V lugares y E caminos.

[Solución de referencia](solucion/Main.java)
</details>
