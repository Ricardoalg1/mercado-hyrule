# D05 · Un atajo de prueba
Mensajeros de Hatelia · Avanzada · 14 min · 10.36.49

La ruta se calcula con shortestPath. Un nuevo camino directo cambia el recorrido mínimo del grafo, aunque el mercado todavía podría recordar la ruta anterior.

## Ensayo guiado
MATCH p = (a)-[*1..2]-(b) // Limita la exploración a uno o dos tramos
RETURN length(p) LIMIT 3 // Muestra la longitud de tres caminos encontrados

## Encargo
Calcula el mínimo número de tramos entre la ruta original y un atajo directo disponible según x=1. Después de x vienen las aldeas de la ruta.

Abre curso/31/D05/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar D05
python3 taller.py ejecutar D05 -- 1 K A T
python3 taller.py pista D05 --nivel 1
python3 taller.py verificar D05
~~~

## Entradas y salidas
- ['1', 'K', 'A', 'T'] → 1
- ['0', 'K', 'A', 'T'] → 2
- ['1', 'K'] → 0
- ['0', 'A', 'B', 'C', 'D'] → 3

## Comprueba tu razonamiento
¿Qué relación reduce el recorrido a un solo tramo?

<details><summary>Explicación tras intentarlo</summary>

Un tramo sin pesos cuesta una unidad. Si el origen ya es el destino no hace falta recorrer el atajo.

[Solución de referencia](solucion/Main.java)
</details>
