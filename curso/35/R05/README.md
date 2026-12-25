# R05 · Dos caminos para ventas.v1
El registro de ventas de Hatelia · Avanzada · 15 min · 10.36.49

Kafka divide el tema ventas.v1 en dos particiones. La clave del mensaje es el ID del pedido. Una posición u offset identifica un registro dentro de su partición. El grupo de despacho consume cada partición en orden.

## Ensayo guiado
int particion = Math.floorMod(17,2); // 1 en este reparto didáctico
int otra = Math.floorMod(18,2); // 0 para la otra clave. El orden solo se garantiza dentro de cada partición

## Encargo
Distribuye una clave numérica x entre y particiones con módulo no negativo. Es un particionador didáctico personalizado.

Abre curso/35/R05/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar R05
python3 taller.py ejecutar R05 -- 8 2
python3 taller.py pista R05 --nivel 1
python3 taller.py verificar R05
~~~

## Entradas y salidas
- ['8', '2'] → 0
- ['7', '2'] → 1
- ['-1', '3'] → 2
- ['0', '2'] → 0

## Comprueba tu razonamiento
¿Qué identifica una posición inequívoca dentro del tema?

<details><summary>Explicación tras intentarlo</summary>

Las claves deben dirigirse siempre a la misma partición cuando su número es estable. El particionador estándar de Kafka usa otra función.

[Solución de referencia](solucion/Main.java)
</details>
