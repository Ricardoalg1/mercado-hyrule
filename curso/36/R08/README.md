# R08 · Entrega con confirmación
Paquetes para Tarrey · Avanzada · 15 min · 10.36.49

Despacho publica una tarea persistente. Espera la confirmación del broker y comprueba que el mensaje no haya sido devuelto por falta de ruta. Solo entonces puede avanzar el consumidor de Kafka. El acuse del consumidor de RabbitMQ es otro paso.

## Ensayo guiado
boolean persistido = false; // El almacén aún no confirmó la escritura
String accion = persistido ? "ack" : "reintentar"; // Se evita confirmar una tarea incompleta

## Encargo
Para una confirmación de broker x=1 y una devolución por ausencia de ruta y=1, decide enviado solo si llegó confirmación sin devolución. En otro caso devuelve reintentar.

Abre curso/36/R08/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar R08
python3 taller.py ejecutar R08 -- 1 0
python3 taller.py pista R08 --nivel 1
python3 taller.py verificar R08
~~~

## Entradas y salidas
- ['1', '0'] → enviado
- ['1', '1'] → reintentar
- ['0', '1'] → reintentar
- ['0', '0'] → reintentar

## Comprueba tu razonamiento
Si RabbitMQ falla antes de confirmar, ¿qué debe hacer despacho?

<details><summary>Explicación tras intentarlo</summary>

El broker puede aceptar una publicación sin entregarla a la cola deseada. Observa también los mensajes devueltos.

[Solución de referencia](solucion/Main.java)
</details>
