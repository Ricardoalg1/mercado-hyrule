# M03 · La carreta vacía
Kakariko · Inicial · 16 min · 10.36.49

El recorrido suma las entregas. Saltar una vuelta conserva las que faltan. Salir del bucle por completo descartaría las cajas posteriores a una vacía.

## Ensayo guiado
for (int x : new int[]{4, -1, 6}) {
    if (x < 0) continue;
    System.out.println(x); // imprime 4 y después 6
}

## Encargo
Recorre las cajas en orden. Si la caja vale cero salta la iteración con continue. Conserva la línea stock += caja; para que el inspector mida cuántas cajas procesas.

Abre curso/01/M03/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M03
python3 taller.py ejecutar M03 -- 2 3
python3 taller.py pista M03 --nivel 1
python3 taller.py verificar M03
~~~

## Entradas y salidas
- ['2', '3'] → 5
- ['2', '0', '3'] → 5
- ['0'] → 0
- ['0', '0', '7'] → 7
- ['4', '0', '6', '0', '1'] → 11
- [] → 0

## Comprueba tu razonamiento
Omite solo la caja vacía y sigue contando las siguientes.

<details><summary>Explicación tras intentarlo</summary>

Una caja vacía no acaba el viaje. Saltar la suma y sumar cero dan el mismo total, pero solo la primera opción evita procesarla. Con 2, 0 y 3 se suman las dos entregas. Un break cortaría la ruta y dejaría solo 2.

[Solución de referencia](solucion/Main.java)
</details>
