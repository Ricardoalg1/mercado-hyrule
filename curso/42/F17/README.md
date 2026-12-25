# F17 · El lote de flechas
Bolsa de Kakariko · Intermedia · 14 min · 10.36.49

Un record genera accesores y compara sus componentes por valor. Para String e int el lote puede tratarse como un valor inmutable.

## Ensayo guiado
new Lote("sol","3").equals(new Lote("sol","4")) // false

## Encargo
Compara los dos paquetes por nombre y cantidad. Recibe nombre, cantidad, nombre y cantidad.

Abre curso/42/F17/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F17
python3 taller.py ejecutar F17 -- a 1 a 1
python3 taller.py pista F17 --nivel 1
python3 taller.py verificar F17
~~~

## Entradas y salidas
- ['a', '1', 'a', '1'] → true
- ['a', '1', 'a', '2'] → false
- ['a', '1', 'b', '1'] → false

## Comprueba tu razonamiento
¿Qué expresión verifica que representan el mismo pedido?

<details><summary>Explicación tras intentarlo</summary>

El record compara todos los componentes en orden. equals compara los datos de estos registros. == compara las referencias.

[Solución de referencia](solucion/Main.java)
</details>
