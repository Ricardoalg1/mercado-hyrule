# F49 · El anuncio del pedido
Atalaya del mercado · Intermedia · 16 min · 10.36.49

Checkout comunica un hecho después de guardar el pedido. Transporta el identificador en vez de divulgar todos los datos del comprador.

## Ensayo guiado
bus.publishEvent("fin"); // avisa a los interesados

## Encargo
Publica cada ID en el publicador Spring de prueba y muestra los eventos capturados.

Abre curso/48/F49/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F49
python3 taller.py ejecutar F49 -- A B
python3 taller.py pista F49 --nivel 1
python3 taller.py verificar F49
~~~

## Entradas y salidas
- ['A', 'B'] → [A, B]
- [] → []
- ['A', 'A'] → [A, A]

## Comprueba tu razonamiento
Escribe el método de ApplicationEventPublisher.

<details><summary>Explicación tras intentarlo</summary>

El publicador delega en un receptor de prueba que conserva el orden. Un evento de aplicación permite añadir receptores locales. La entrega duradera requiere otra estrategia.

[Solución de referencia](solucion/Main.java)
</details>
