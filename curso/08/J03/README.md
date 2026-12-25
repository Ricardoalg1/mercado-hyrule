# J03 · Genéricos del almacén
Kakariko · Intermedia · 19 min · 10.36.49

Una colección que entrega elementos puede usar un límite superior. Una que los recibe admite un límite inferior. Los genéricos de Java son invariantes.

## Ensayo guiado
List<Number> destino = new ArrayList<>(); // Admite distintos números
List<? super Integer> salida = destino; // Se permite añadir enteros
salida.add(7); // destino contiene 7

## Encargo
Copia las bebidas desde una lista de Bebida a un destino de objetos sin borrar el alimento. Imprime el tamaño total.

Abre curso/08/J03/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J03
python3 taller.py ejecutar J03 -- agua leche
python3 taller.py pista J03 --nivel 1
python3 taller.py verificar J03
~~~

## Entradas y salidas
- ['agua', 'leche'] → 3
- ['agua'] → 2
- [] → 1
- ['agua', 'te', 'jugo'] → 4

## Comprueba tu razonamiento
¿Qué parámetro permite añadir bebidas a listas de Bebida o ItemCatalogo?

<details><summary>Explicación tras intentarlo</summary>

La fuente produce elementos de T y el destino admite T o cualquier supertipo. El índice cero pertenece al alimento.

[Solución de referencia](solucion/Main.java)
</details>
