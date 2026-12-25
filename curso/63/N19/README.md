# N19 · Grafos con DFS
Minas de Eldin · Intermedia · 20 min · 10.36.49

Las listas de adyacencia asocian cada lugar con sus salidas. Usa una pila para profundizar en la última rama. Marcar visitados evita repetir destinos compartidos. Tiempo O(V+E) para V lugares y E caminos.

## Ensayo guiado
Con S→X,Y y Y→W se visita S,Y,W,X.

## Encargo
Visita desde la aldea indicada. Inserta vecinos al final en el orden del mapa y retira según DFS.

Abre curso/63/N19/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N19
python3 taller.py ejecutar N19 -- A
python3 taller.py pista N19 --nivel 1
python3 taller.py verificar N19
~~~

## Entradas y salidas
- ['A'] → [A, C, D, B]
- ['C'] → [C, D]
- ['D'] → [D]
- ['Z'] → [Z]

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['A']?

<details><summary>Explicación tras intentarlo</summary>

Piensa si debe salir el destino más antiguo o el último agregado. Las listas de adyacencia asocian cada lugar con sus salidas. Usa una pila para profundizar en la última rama. Marcar visitados evita repetir destinos compartidos. Tiempo O(V+E) para V lugares y E caminos.

[Solución de referencia](solucion/Main.java)
</details>
