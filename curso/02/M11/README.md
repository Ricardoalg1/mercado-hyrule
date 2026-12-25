# M11 · El depósito del envase
Rancho Lon Lon · Inicial · 16 min · 10.36.49

Un desbordamiento entero puede convertir un precio alto en un número negativo. El depósito debe sumarse con una operación que lance ArithmeticException si excede el rango.

## Ensayo guiado
Math.subtractExact(9, 4) // devuelve 5

## Encargo
Suma base y depósito. Detecta los desbordamientos de int.

Abre curso/02/M11/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M11
python3 taller.py ejecutar M11 -- 20 2
python3 taller.py pista M11 --nivel 1
python3 taller.py verificar M11
~~~

## Entradas y salidas
- ['20', '2'] → 22
- ['2147483647', '2'] → desborde
- ['0', '1'] → 1

## Comprueba tu razonamiento
Suma dos rupias sin ocultar un desbordamiento.

<details><summary>Explicación tras intentarlo</summary>

Si se excede el rango, una operación exacta lanza ArithmeticException. Una operación común puede convertir el importe en negativo. Una botella de 20 cuesta 22 con el envase. Si la suma supera el límite de int, el cálculo falla en vez de devolver un precio negativo.

[Solución de referencia](solucion/Main.java)
</details>
