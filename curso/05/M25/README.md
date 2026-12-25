# M25 · El nombre de la aldea
Akkala · Intermedia · 17 min · 10.36.49

Agrupa las propiedades del catálogo bajo un prefijo. El binding convierte valores al tipo del constructor. Un placeholder de propiedades y una expresión SpEL tienen sintaxis distinta.

## Ensayo guiado
var atributo = String.class.getAnnotation(Deprecated.class); // null si falta

## Encargo
Enlaza Ajustes con el prefijo catalogo. El inspector comprueba el prefijo introducido.

Abre curso/05/M25/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M25
python3 taller.py ejecutar M25 -- catalogo
python3 taller.py pista M25 --nivel 1
python3 taller.py verificar M25
~~~

## Entradas y salidas
- ['catalogo'] → true
- ['catalogos'] → false
- ['feria'] → false

## Comprueba tu razonamiento
Vincula catalogo.nombre al record Ajustes.

<details><summary>Explicación tras intentarlo</summary>

El prefijo agrupa las propiedades relacionadas en un tipo de Java. El prefijo agrupa los ajustes de la tienda. El valor de catalogo.nombre se inyecta en el objeto de configuración.

[Solución de referencia](solucion/Main.java)
</details>
