# M10 · La botella retornable
Rancho Lon Lon · Inicial · 18 min · 10.36.49

Una Bebida es un ItemCatalogo. Al construirla, super(p) inicializa la ficha compartida. El precio final se decide por el tipo concreto en tiempo de ejecución.

## Ensayo guiado
class Arco extends Arma { int golpes(){ return 3; } }

## Encargo
Relaciona Bebida con Articulo para poder consultar el precio a través del tipo base.

Abre curso/02/M10/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M10
python3 taller.py ejecutar M10 -- 20
python3 taller.py pista M10 --nivel 1
python3 taller.py verificar M10
~~~

## Entradas y salidas
- ['20'] → 22
- ['1'] → 3
- ['11'] → 13

## Comprueba tu razonamiento
Vincula la bebida con su superclase.

<details><summary>Explicación tras intentarlo</summary>

La clase base establece la operación y la subclase concreta aporta el cuerpo. Bebida reutiliza el producto base y cambia la regla de precio sin duplicar el inventario.

[Solución de referencia](solucion/Main.java)
</details>
