# D09 · La ruta desactualizada
El mapa de Beedle · Avanzada · 17 min · 10.36.49

Un cambio en Neo4j no modifica de inmediato una respuesta ya guardada. Invalidar solo el destino afectado reduce la cantidad de lecturas que vuelven al origen.

## Ensayo guiado
SET ejemplo:precio 12 // Conserva una copia del precio
DEL ejemplo:precio // El cambio del catálogo invalida la copia
GET ejemplo:precio // Deberá consultarse el origen

## Encargo
La caché empieza con una ruta de tres tramos. Procesa atajo que cambia el origen a uno e invalidar que vacía la copia. Devuelve la longitud en la siguiente lectura.

Abre curso/32/D09/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar D09
python3 taller.py ejecutar D09 -- atajo
python3 taller.py pista D09 --nivel 1
python3 taller.py verificar D09
~~~

## Entradas y salidas
- ['atajo'] → 3
- ['atajo', 'invalidar'] → 1
- ['invalidar'] → 3
- [] → 3

## Comprueba tu razonamiento
¿Qué clave retiras para actualizar Tarrey?

<details><summary>Explicación tras intentarlo</summary>

Una escritura al grafo no cambia una copia ya almacenada. Al invalidarla, la siguiente lectura consulta el origen.

[Solución de referencia](solucion/Main.java)
</details>
