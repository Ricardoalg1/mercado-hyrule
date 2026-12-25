# M14 · Los estantes de Purah
Hatelia · Intermedia · 13 min · 10.36.49

El mapa en memoria no promete orden de recorrido. Antes de presentar el resultado, el comparador obtiene el ID de cada ficha. La operación terminal toList materializa la vista.

## Ensayo guiado
List.of(6,2).stream().sorted().toList() // [2, 6]

## Encargo
Ordena los ID numéricamente de menor a mayor, conservando repetidos.

Abre curso/03/M14/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M14
python3 taller.py ejecutar M14 -- 2 1
python3 taller.py pista M14 --nivel 1
python3 taller.py verificar M14
~~~

## Entradas y salidas
- ['2', '1'] → [1, 2]
- ['12', '3', '3'] → [3, 3, 12]
- [] → []

## Comprueba tu razonamiento
Ordena por identificador las fichas devueltas.

<details><summary>Explicación tras intentarlo</summary>

Convierte a número antes de comparar, pues como texto 12 viene antes de 3. El comparador ordena por identificador. El orden de recorrido del almacén en memoria no es un contrato.

[Solución de referencia](solucion/Main.java)
</details>
