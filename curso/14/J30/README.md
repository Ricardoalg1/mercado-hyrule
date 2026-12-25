# J30 · Grafos de caravanas
Biblioteca de Hyrule · Intermedia · 19 min · 10.36.49

En Neo4j los nodos representan aldeas y las relaciones representan caminos. Un repositorio maneja entidades y una consulta de grafo puede recorrer varios saltos.

## Ensayo guiado
var visitadas = new HashSet<>(List.of("A")); // Se empieza en A
visitadas.addAll(List.of("B","C")); // Primer tramo, se descubren B y C
visitadas.addAll(List.of("C","D")); // En el segundo solo D es nueva

## Encargo
Desde el nodo indicado cuenta las otras aldeas distintas alcanzables en uno o dos tramos dirigidos.

Abre curso/14/J30/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J30
python3 taller.py ejecutar J30 -- A
python3 taller.py pista J30 --nivel 1
python3 taller.py verificar J30
~~~

## Entradas y salidas
- ['A'] → 3
- ['B'] → 2
- ['C'] → 3
- ['D'] → 0

## Comprueba tu razonamiento
¿Qué problema encaja con un recorrido de relaciones?

<details><summary>Explicación tras intentarlo</summary>

Expande solo la primera frontera. Un conjunto descarta repeticiones y eliminar el origen evita contarlo en un ciclo.

[Solución de referencia](solucion/Main.java)
</details>
