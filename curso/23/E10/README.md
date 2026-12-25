# E10 · Índices compuestos
Archivo de la Ciudadela · Avanzada · 17 min · 10.36.49

Un índice B-tree por aldea y después por precio sirve para restringir la aldea y recorrer un intervalo ordenado de precios. Mantener índices cuesta escrituras.

## Ensayo guiado
CREATE INDEX ix ON puesto(aldea,precio) // Ordena primero por aldea y luego por precio
SELECT precio FROM puesto WHERE aldea='Lago' AND precio<8 // Acota una franja dentro de Lago

## Encargo
Filtra por aldea y rango inclusivo de precios x implícito en los parámetros aldea mínimo máximo. Las fichas restantes son aldea:precio. Cuenta coincidencias.

Abre curso/23/E10/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E10
python3 taller.py ejecutar E10 -- K 2 5 K:2 K:5 T:3
python3 taller.py pista E10 --nivel 1
python3 taller.py verificar E10
~~~

## Entradas y salidas
- ['K', '2', '5', 'K:2', 'K:5', 'T:3'] → 2
- ['A', '1', '3', 'B:2'] → 0
- ['K', '1', '1'] → 0
- ['A', '2', '2', 'A:2'] → 1

## Comprueba tu razonamiento
¿Qué consulta se ajusta directamente a ese orden?

<details><summary>Explicación tras intentarlo</summary>

La igualdad fija un prefijo del índice. Después se recorre un tramo contiguo de precios.

[Solución de referencia](solucion/Main.java)
</details>
