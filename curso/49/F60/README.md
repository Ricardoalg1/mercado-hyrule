# F60 · La última entrega
Prueba de la ciudadela · Intermedia · 15 min · 10.36.49

Amplía la API con un artículo nuevo y demuestra la historia completa desde la cotización hasta el reintento.

## Ensayo guiado
var nuevo=ids.add("B"); // false si ya existía

## Encargo
Procesa claves de pedido de escudos. Cada operación nueva vale 60. Muestra el total de claves únicas y después el importe.

Abre curso/49/F60/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F60
python3 taller.py ejecutar F60 -- A A
python3 taller.py pista F60 --nivel 1
python3 taller.py verificar F60
~~~

## Entradas y salidas
- ['A', 'A'] → 1 60
- ['A', 'B', 'A'] → 2 120
- [] → 0 0

## Comprueba tu razonamiento
¿Qué combinación cumple el contrato del proyecto?

<details><summary>Explicación tras intentarlo</summary>

Set.add informa si el ID se insertó por primera vez. El conjunto en memoria se pierde al reiniciar. La primera petición crea, la segunda recupera y la tercera oculta el pedido a otro usuario. Comprueba también que el contador aumenta solo una vez.

[Solución de referencia](solucion/Main.java)
</details>
