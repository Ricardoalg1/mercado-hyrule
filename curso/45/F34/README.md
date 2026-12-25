# F34 · Una sola entrega
Archivo real · Intermedia · 14 min · 10.36.49

Un corte puede ocurrir después de confirmar la compra. Repetir la misma clave y el mismo contenido debe recuperar el recibo.

## Ensayo guiado
Set.of("A","B").size() // 2

## Encargo
Cuenta pedidos distintos según la clave de idempotencia.

Abre curso/45/F34/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F34
python3 taller.py ejecutar F34 -- A A
python3 taller.py pista F34 --nivel 1
python3 taller.py verificar F34
~~~

## Entradas y salidas
- ['A', 'A'] → 1
- ['A', 'A', 'B'] → 2
- [] → 0

## Comprueba tu razonamiento
¿Cuál es el resultado definido para el reintento secuencial?

<details><summary>Explicación tras intentarlo</summary>

La misma clave no debe generar otro pedido. La consulta devuelve el pedido existente sin facturarlo otra vez. La primera respuesta incluye Location.

[Solución de referencia](solucion/Main.java)
</details>
