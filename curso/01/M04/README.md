# M04 · El cuaderno de Impa
Kakariko · Inicial · 16 min · 10.36.49

Una lista genérica limita qué puede guardarse. Aquí cada entrada reúne cuatro valores. Java convierte el id primitivo a Long y el stock a Integer al construir la ficha.

## Ensayo guiado
var ids = new ArrayList<Long>();
ids.add(7L); // tamaño 1

## Encargo
Construye un inventario de fichas Producto, una por cada ID recibido. Imprime su tamaño.

Abre curso/01/M04/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M04
python3 taller.py ejecutar M04 -- 1 2
python3 taller.py pista M04 --nivel 1
python3 taller.py verificar M04
~~~

## Entradas y salidas
- ['1', '2'] → 2
- [] → 0
- ['3', '5', '7'] → 3

## Comprueba tu razonamiento
Declara el tipo de los elementos de la lista del mercado.

<details><summary>Explicación tras intentarlo</summary>

La parte entre ángulos decide qué admite add. Long recibe por autoboxing el long de parseLong. El parámetro de tipo permite al compilador detectar si intentas guardar una rupia suelta en lugar de una ficha.

[Solución de referencia](solucion/Main.java)
</details>
