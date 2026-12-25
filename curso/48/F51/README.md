# F51 · El contador del gremio
Atalaya del mercado · Intermedia · 17 min · 10.36.49

Un contador acumula sucesos. Usa etiquetas de cardinalidad limitada para evitar una serie por usuario.

## Ensayo guiado
var n=contador.count(); // lee sin alterar

## Encargo
Incrementa el contador Micrometer por cada pedido confirmado (ok).

Abre curso/48/F51/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F51
python3 taller.py ejecutar F51 -- ok error ok
python3 taller.py pista F51 --nivel 1
python3 taller.py verificar F51
~~~

## Entradas y salidas
- ['ok', 'error', 'ok'] → 2
- ['error'] → 0
- ['ok'] → 1

## Comprueba tu razonamiento
Completa la operación que añade una unidad.

<details><summary>Explicación tras intentarlo</summary>

El contador solo aumenta con resultados válidos, sin etiquetas por ID. Repetir una compra ya registrada no debe aumentar el contador. El valor en memoria se reinicia al arrancar.

[Solución de referencia](solucion/Main.java)
</details>
