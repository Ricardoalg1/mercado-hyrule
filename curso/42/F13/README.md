# F13 · Una bolsa por viajero
Bolsa de Kakariko · Intermedia · 20 min · 10.36.49

Cada objeto mantiene su propio estado. Dos bolsas creadas con new pueden tener el mismo valor inicial y pertenecer a personas distintas.

## Ensayo guiado
var b = a; // ambas referencias apuntan a la misma bolsa

## Encargo
Crea dos bolsas distintas con el mismo saldo. Gasta una rupia de la primera e imprime el saldo de la otra.

Abre curso/42/F13/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F13
python3 taller.py ejecutar F13 -- 25
python3 taller.py pista F13 --nivel 1
python3 taller.py verificar F13
~~~

## Entradas y salidas
- ['25'] → 25
- ['1'] → 1
- ['8'] → 8

## Comprueba tu razonamiento
¿Qué saldo tiene b?

<details><summary>Explicación tras intentarlo</summary>

Asignar b=a comparte el objeto. Una construcción crea estado independiente. Cada new crea una bolsa independiente. Prueba a cambiar b por una referencia a a.

[Solución de referencia](solucion/Main.java)
</details>
