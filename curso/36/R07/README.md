# R07 · Una tarea por paquete
Paquetes para Tarrey · Avanzada · 13 min · 10.36.49

Kafka conserva el hecho de que hubo una venta. Despacho crea una orden de preparación en RabbitMQ con el ID, la partición y el offset. Un consumidor del mercado registra la preparación en H2.

## Ensayo guiado
var tareas = new ArrayDeque<>(List.of("A","B")); // Dos encargos en cola
String una = tareas.poll(); // El primer trabajador recibe A
String otra = tareas.poll(); // El segundo recibe B

## Encargo
Forma la clave de tarea pedido:partición:offset con los tres argumentos.

Abre curso/36/R07/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar R07
python3 taller.py ejecutar R07 -- A 0 8
python3 taller.py pista R07 --nivel 1
python3 taller.py verificar R07
~~~

## Entradas y salidas
- ['A', '0', '8'] → A:0:8
- ['B', '1', '20'] → B:1:20
- ['73', '0', '0'] → 73:0:0
- ['Z', '3', '5'] → Z:3:5

## Comprueba tu razonamiento
¿Qué mide messages_unacknowledged?

<details><summary>Explicación tras intentarlo</summary>

La partición y el offset localizan un registro dentro del tema. El pedido conecta el mensaje con la venta.

[Solución de referencia](solucion/Main.java)
</details>
