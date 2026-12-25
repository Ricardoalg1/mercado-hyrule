# E18 · Aislamiento
Archivo de la Ciudadela · Avanzada · 16 min · 10.36.49

Una lectura seguida de una escritura sin protección puede perder actualizaciones. Los niveles de aislamiento determinan qué anomalías son posibles.

## Ensayo guiado
SET TRANSACTION ISOLATION LEVEL SERIALIZABLE // El resultado debe equivaler a algún orden secuencial
UPDATE saldo SET monto = monto - 4 WHERE monto >= 4 // Si hay conflicto de serialización, vuelve al principio de la transacción

## Encargo
Aplica a saldo inicial x los importes restantes de izquierda a derecha. Rechaza cada cobro sin fondos e imprime el saldo.

Abre curso/23/E18/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E18
python3 taller.py ejecutar E18 -- 5 4 4
python3 taller.py pista E18 --nivel 1
python3 taller.py verificar E18
~~~

## Entradas y salidas
- ['5', '4', '4'] → 1
- ['7', '10', '3'] → 4
- ['0', '1'] → 0
- ['8', '2', '6'] → 0

## Comprueba tu razonamiento
Si una transacción serializable aborta por conflicto, ¿qué reintentas de forma acotada?

<details><summary>Explicación tras intentarlo</summary>

Un orden serial es una referencia para evaluar concurrencia. Relee el saldo después de cada cambio.

[Solución de referencia](solucion/Main.java)
</details>
