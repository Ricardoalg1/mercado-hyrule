# F14 · El sello del mercader
Bolsa de Kakariko · Intermedia · 16 min · 10.36.49

La única operación de gasto debe proteger el saldo. Evita que otra clase pueda escribir directamente en él.

## Ensayo guiado
class Caja { public int total; } // total queda expuesto

## Encargo
Restringe saldo a la clase y verifica por reflexión si el campo indicado en la bolsa es privado.

Abre curso/42/F14/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F14
python3 taller.py ejecutar F14 -- saldo
python3 taller.py pista F14 --nivel 1
python3 taller.py verificar F14
~~~

## Entradas y salidas
- ['saldo'] → true
- ['nombre'] → false
- ['id'] → false

## Comprueba tu razonamiento
Escribe el modificador que restringe el campo a la clase.

<details><summary>Explicación tras intentarlo</summary>

El modificador controla quién puede cambiar directamente el campo. El método balance() expone una lectura sin ofrecer un setter que se salte las reglas.

[Solución de referencia](solucion/Main.java)
</details>
