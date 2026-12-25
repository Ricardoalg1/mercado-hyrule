# N25 · Patrón de diseño Strategy
Laboratorio de Akkala · Avanzada · 15 min · 10.36.49

Una estrategia encapsula una forma de calcular. El cliente recibe una función con el mismo contrato para cualquier política. Evita crear jerarquías complejas si solo cambian constantes.

## Ensayo guiado
IntUnaryOperator tercio = p -> p/3; // transforma 12 en 4

## Encargo
Elige la estrategia feria que rebaja un cuarto entero o la estrategia normal. Recibe política y precio.

Abre curso/64/N25/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N25
python3 taller.py ejecutar N25 -- feria 40
python3 taller.py pista N25 --nivel 1
python3 taller.py verificar N25
~~~

## Entradas y salidas
- ['feria', '40'] → 30
- ['normal', '40'] → 40
- ['feria', '7'] → 6

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['feria', '40']?

<details><summary>Explicación tras intentarlo</summary>

Selecciona la operación una sola vez antes de procesar el precio. Una estrategia encapsula una forma de calcular. El cliente recibe una función con el mismo contrato para cualquier política. Evita crear jerarquías complejas si solo cambian constantes.

[Solución de referencia](solucion/Main.java)
</details>
