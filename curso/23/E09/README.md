# E09 · SQL y NoSQL
Archivo de la Ciudadela · Avanzada · 16 min · 10.36.49

Una reserva modifica stock y crea un recibo. La consulta del escaparate puede usar un modelo de lectura desnormalizado. Cada motor tiene garantías concretas.

## Ensayo guiado
UPDATE posada SET libres = libres - 1 WHERE id = 5 AND libres > 0 // Descuenta una habitación solo si queda alguna
SELECT libres FROM posada WHERE id = 5 // Lee la cantidad después del cambio

## Encargo
Aplica una compra de y sobre stock x solo si hay existencias y el recibo se pudo guardar (z=1). Devuelve stock/recibos.

Abre curso/23/E09/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E09
python3 taller.py ejecutar E09 -- 2 1 1
python3 taller.py pista E09 --nivel 1
python3 taller.py verificar E09
~~~

## Entradas y salidas
- ['2', '1', '1'] → 1/1
- ['2', '3', '1'] → 2/0
- ['5', '2', '0'] → 5/0
- ['1', '1', '1'] → 0/1

## Comprueba tu razonamiento
¿Qué priorizas al escoger el almacén de ventas?

<details><summary>Explicación tras intentarlo</summary>

El descuento y el recibo pertenecen a la misma transacción. Un fallo revierte ambos efectos.

[Solución de referencia](solucion/Main.java)
</details>
