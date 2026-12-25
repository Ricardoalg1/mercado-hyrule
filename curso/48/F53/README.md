# F53 · La señal interrumpida
Atalaya del mercado · Intermedia · 15 min · 10.36.49

Un servicio de precios remoto necesita límites de tiempo. Reintenta fallos transitorios solo si la operación es segura y queda presupuesto.

## Ensayo guiado
120+40+120 // 280 ms

## Encargo
Decide si caben dos intentos de duración b y una pausa c en el presupuesto a.

Abre curso/48/F53/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F53
python3 taller.py ejecutar F53 -- 600 250 50
python3 taller.py pista F53 --nivel 1
python3 taller.py verificar F53
~~~

## Entradas y salidas
- ['600', '250', '50'] → true
- ['500', '250', '50'] → false
- ['550', '250', '50'] → true

## Comprueba tu razonamiento
¿Cuánto margen queda sin contar otros costes?

<details><summary>Explicación tras intentarlo</summary>

La espera cuenta una sola vez entre los dos intentos. 250 + 50 + 250 suma 550. La serialización y la red también consumen tiempo.

[Solución de referencia](solucion/Main.java)
</details>
