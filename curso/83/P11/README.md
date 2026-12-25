# P11 · Presupuesto de errores
Torre de Hatelia · Avanzada · 16 min · 10.36.49

Un SLO define un objetivo medible de servicio durante una ventana. Para un 99 por ciento de éxito se tolera a lo sumo una solicitud fallida por cada cien. Cuando se agota el presupuesto se prioriza la fiabilidad.

## Ensayo guiado
Sobre 250 solicitudes se admiten dos fallos. Tres fallos ya representan 1,2 %.

## Encargo
Recibes solicitudes x y fallos y. Calcula cuántos fallos más admite el objetivo del 99 %, con mínimo cero.

Abre curso/83/P11/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar P11
python3 taller.py ejecutar P11 -- 1000 3
python3 taller.py pista P11 --nivel 1
python3 taller.py verificar P11
~~~

## Entradas y salidas
- ['1000', '3'] → 7
- ['99', '0'] → 0
- ['200', '3'] → 0
- ['500', '5'] → 0

## Comprueba tu razonamiento
¿Cuántos fallos admite un objetivo de 99 % sobre mil peticiones?

<details><summary>Explicación tras intentarlo</summary>

Trunca la capacidad al número entero de fallos tolerables y descuenta los ya consumidos.

[Solución de referencia](solucion/Main.java)
</details>
