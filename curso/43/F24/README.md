# F24 · El límite de rupias
Gremio de mercaderes · Intermedia · 16 min · 10.36.49

La multiplicación de int puede desbordar y devolver un valor engañoso. Haz que el fallo sea visible.

## Ensayo guiado
Math.subtractExact(9, 4) // devuelve 5

## Encargo
Multiplica el precio por las unidades y detecta desbordamiento.

Abre curso/43/F24/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F24
python3 taller.py ejecutar F24 -- 40 2
python3 taller.py pista F24 --nivel 1
python3 taller.py verificar F24
~~~

## Entradas y salidas
- ['40', '2'] → 80
- ['2147483647', '2'] → desborde
- ['3', '0'] → 0

## Comprueba tu razonamiento
Completa el método que lanza ArithmeticException al desbordar.

<details><summary>Explicación tras intentarlo</summary>

Si se excede el rango, una operación exacta lanza ArithmeticException. Una operación común puede convertir el importe en negativo. Un precio demasiado grande deja de generar una cotización inválida.

[Solución de referencia](solucion/Main.java)
</details>
