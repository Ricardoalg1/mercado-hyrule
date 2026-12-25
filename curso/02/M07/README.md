# M07 · El encargo de Malon
Rancho Lon Lon · Inicial · 19 min · 10.36.49

Un método de interfaz con implementación reutilizable puede invocar una operación que distintas clases resuelven de manera diferente. Así una sola regla multiplica el precio final por las unidades.

## Ensayo guiado
interface Pesable { int gramos(); default int kilo() { return gramos()/1000; } }

## Encargo
Implementa el método compartido lote

Abre curso/02/M07/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M07
python3 taller.py ejecutar M07 -- 20 2
python3 taller.py pista M07 --nivel 1
python3 taller.py verificar M07
~~~

## Entradas y salidas
- ['20', '2'] → 44
- ['1', '3'] → 9
- ['9', '0'] → 0

## Comprueba tu razonamiento
Añade el modificador que permite heredar esta implementación de lote.

<details><summary>Explicación tras intentarlo</summary>

Primero añade dos rupias por botella y después multiplica por las unidades. Cada tasador hereda la operación para lotes y aporta su propia forma de calcular una unidad.

[Solución de referencia](solucion/Main.java)
</details>
