# M09 · La receta pendiente
Rancho Lon Lon · Inicial · 18 min · 10.36.49

Todos los artículos comparten una ficha y un precio base. La operación final varía por tipo. Una clase abstracta puede tener constructor y operaciones concretas, y dejar una operación pendiente.

## Ensayo guiado
abstract class Arma { abstract int golpes(); }

## Encargo
Exige que cada artículo implemente su precio.

Abre curso/02/M09/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M09
python3 taller.py ejecutar M09 -- 20
python3 taller.py pista M09 --nivel 1
python3 taller.py verificar M09
~~~

## Entradas y salidas
- ['20'] → 22
- ['1'] → 3
- ['11'] → 13

## Comprueba tu razonamiento
Exige a cada clase concreta que proporcione su cálculo.

<details><summary>Explicación tras intentarlo</summary>

La clase base establece la operación y la subclase concreta aporta el cuerpo. La firma declara una obligación sin proporcionar el cuerpo. La primera subclase concreta deberá implementarla.

[Solución de referencia](solucion/Main.java)
</details>
