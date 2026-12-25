# M18 · La oferta del arco
Hatelia · Intermedia · 16 min · 10.36.49

Tras comprobar las existencias, transforma una ficha presente en una cotización. Si no hay unidades suficientes, la función de precio no se ejecuta y se conserva la ausencia.

## Ensayo guiado
Optional.of(4).map(n -> n+1).orElse(0) // 5

## Encargo
Recibe precio, stock y cantidad solicitada. Cotiza sin modificar existencias o devuelve -1 si faltan.

Abre curso/03/M18/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M18
python3 taller.py ejecutar M18 -- 40 2 2
python3 taller.py pista M18 --nivel 1
python3 taller.py verificar M18
~~~

## Entradas y salidas
- ['40', '2', '2'] → 80
- ['40', '2', '3'] → -1
- ['10', '8', '3'] → 30

## Comprueba tu razonamiento
Convierte Optional de Producto a Optional de Quote mediante la función de Pricing.

<details><summary>Explicación tras intentarlo</summary>

La transformación solo se ejecuta si el valor superó el filtro. Si hay unidades suficientes, map transforma la ficha en una cotización. Si faltan, la oferta queda vacía.

[Solución de referencia](solucion/Main.java)
</details>
