# J21 · Última unidad en dos JVM
Archivo de Akkala · Intermedia · 24 min · 10.36.49

Dos nodos pueden leer el mismo stock. Un UPDATE condicionado por stock suficiente convierte comprobación y descuento en una operación del motor.

## Ensayo guiado
UPDATE posada SET camas = camas - 2 WHERE camas >= 2 // Si había 3, queda 1. Al repetir, la condición falla y se modifican cero filas

## Encargo
Intenta dos descuentos de y sobre stock x mediante UPDATE condicional. Imprime el número de descuentos aceptados.

Abre curso/12/J21/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J21
python3 taller.py ejecutar J21 -- 1 1
python3 taller.py pista J21 --nivel 1
python3 taller.py verificar J21
~~~

## Entradas y salidas
- ['1', '1'] → 1
- ['0', '1'] → 0
- ['4', '2'] → 2
- ['5', '3'] → 1

## Comprueba tu razonamiento
¿Qué resultado indica que no se descontó ninguna unidad?

<details><summary>Explicación tras intentarlo</summary>

Incluye la condición en la escritura para evitar la separación entre comprobar y descontar. Cada ejecución devuelve el número de filas afectadas.

[Solución de referencia](solucion/Main.java)
</details>
