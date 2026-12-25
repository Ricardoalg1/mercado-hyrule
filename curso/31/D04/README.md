# D04 · Paradas y relaciones
Mensajeros de Hatelia · Avanzada · 14 min · 10.36.49

En el grafo de práctica hay cinco paradas y caminos con coste uniforme. La consulta puede recorrer los caminos en ambos sentidos. Es una red inventada para el laboratorio.

## Ensayo guiado
MATCH (a)-[r]->(b) // Busca dos nodos conectados en el sentido de la relación
RETURN type(r), count(*) // Agrupa las conexiones por tipo

## Encargo
Transforma las aldeas consecutivas de una ruta en una lista de aristas dirigidas origen>destino.

Abre curso/31/D04/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar D04
python3 taller.py ejecutar D04 -- K A T
python3 taller.py pista D04 --nivel 1
python3 taller.py verificar D04
~~~

## Entradas y salidas
- ['K', 'A', 'T'] → [K>A, A>T]
- ['K'] → []
- ['K', 'T'] → [K>T]
- ['A', 'B', 'A'] → [A>B, B>A]

## Comprueba tu razonamiento
¿Cuántas relaciones unen Kakariko y Tarrey pasando por Hatelia?

<details><summary>Explicación tras intentarlo</summary>

Una ruta de n nodos no vacía tiene n−1 tramos. Cada llegada sirve de origen al próximo segmento.

[Solución de referencia](solucion/Main.java)
</details>
