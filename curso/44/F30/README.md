# F30 · Carta de rechazo
Mostrador de Hatelia · Intermedia · 14 min · 10.36.49

Un formato estable para errores permite que distintos clientes interpreten el fallo sin analizar mensajes internos.

## Ensayo guiado
ProblemDetail.forStatus(404).getStatus() // 404

## Encargo
Crea un ProblemDetail con el código HTTP recibido sin incluir mensajes internos.

Abre curso/44/F30/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F30
python3 taller.py ejecutar F30 -- 400
python3 taller.py pista F30 --nivel 1
python3 taller.py verificar F30
~~~

## Entradas y salidas
- ['400'] → 400
- ['409'] → 409
- ['503'] → 503

## Comprueba tu razonamiento
¿Qué campo numérico contiene el estado HTTP del problema?

<details><summary>Explicación tras intentarlo</summary>

La factoría genera el objeto de error a partir del código. El campo status reproduce el código. No envíes trazas ni errores de SQL en detail.

[Solución de referencia](solucion/Main.java)
</details>
