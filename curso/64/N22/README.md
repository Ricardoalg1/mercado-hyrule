# N22 · Memoria y garbage collector
Laboratorio de Akkala · Avanzada · 16 min · 10.36.49

El recolector puede liberar un objeto cuando deja de ser alcanzable desde las raíces de la JVM. Borrar una referencia no elimina otras. Medir el número de referencias es determinista, mientras que predecir cuándo correrá el recolector no lo es.

## Ensayo guiado
Al insertar tres entradas en una caché de una plaza quedan dos objetos candidatos a recolección.

## Encargo
Simula una caché que retiene solo los últimos dos objetos. Cuenta cuántas referencias fuertes conserva.

Abre curso/64/N22/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N22
python3 taller.py ejecutar N22 -- a b c d
python3 taller.py pista N22 --nivel 1
python3 taller.py verificar N22
~~~

## Entradas y salidas
- ['a', 'b', 'c', 'd'] → 2
- ['a'] → 1
- [] → 0

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['a', 'b', 'c', 'd']?

<details><summary>Explicación tras intentarlo</summary>

Retira la referencia antigua después de insertar y evita invocar System.gc(). El recolector puede liberar un objeto cuando deja de ser alcanzable desde las raíces de la JVM. Borrar una referencia no elimina otras. Medir el número de referencias es determinista, mientras que predecir cuándo correrá el recolector no lo es.

[Solución de referencia](solucion/Main.java)
</details>
