# F03 · La alforja
La forja de Kakariko · Inicial · 13 min · 10.36.49

List.of crea una lista que no puedes modificar. get busca una posición empezando por cero. El primer objeto ocupa la posición 0.

## Ensayo guiado
List.of("sol","luna").get(0) // sol

## Encargo
Devuelve el segundo artículo de la lista. Recibirás al menos dos nombres.

Abre curso/40/F03/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F03
python3 taller.py ejecutar F03 -- Bow Shield Apple
python3 taller.py pista F03 --nivel 1
python3 taller.py verificar F03
~~~

## Entradas y salidas
- ['Bow', 'Shield', 'Apple'] → Shield
- ['uno', 'dos'] → dos
- ['x', 'y', 'z'] → y

## Comprueba tu razonamiento
Escribe el índice del escudo.

<details><summary>Explicación tras intentarlo</summary>

El primer índice vale cero. Bow ocupa el índice 0 y Shield el 1. El tamaño de esta lista es 3.

[Solución de referencia](solucion/Main.java)
</details>
