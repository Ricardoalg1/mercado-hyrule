# N06 · Estados con enum
Bosque Kolog · Intermedia · 16 min · 10.36.49

Un enum limita los valores válidos a un vocabulario finito. Un switch exhaustivo obliga al compilador a revisar cada estado. Usa una tabla si los estados cambian fuera del programa.

## Ensayo guiado
enum Luz { DIA, NOCHE }
Luz luz=Luz.valueOf("DIA"); // Luz.DIA

## Encargo
Devuelve el siguiente estado del pedido. ENTREGADO permanece igual.

Abre curso/61/N06/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N06
python3 taller.py ejecutar N06 -- NUEVO
python3 taller.py pista N06 --nivel 1
python3 taller.py verificar N06
~~~

## Entradas y salidas
- ['NUEVO'] → LISTO
- ['LISTO'] → ENTREGADO
- ['ENTREGADO'] → ENTREGADO

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['NUEVO']?

<details><summary>Explicación tras intentarlo</summary>

Agrupa en una rama los estados con el mismo destino. Un enum limita los valores válidos a un vocabulario finito. Un switch exhaustivo obliga al compilador a revisar cada estado. Usa una tabla si los estados cambian fuera del programa.

[Solución de referencia](solucion/Main.java)
</details>
