# R09 · Un pedido, un paquete
Paquetes para Tarrey · Avanzada · 14 min · 10.36.49

Una interrupción después de entregar una tarea y antes de confirmar su posición puede provocar otra entrega. La caja bloquea la fila del pedido y comprueba si ya se preparó. Los mensajes repetidos aumentan un contador.

## Ensayo guiado
var paquetes = new HashSet<String>(); // Un paquete por ID
paquetes.add("Z7"); // Prepara la entrega
paquetes.add("Z7"); // El conjunto sigue teniendo un paquete

## Encargo
Cada tarea tiene pedido:partición:offset. Cuenta paquetes únicos por pedido incluso si cambió la posición de Kafka.

Abre curso/36/R09/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar R09
python3 taller.py ejecutar R09 -- A:0:1 A:0:2
python3 taller.py pista R09 --nivel 1
python3 taller.py verificar R09
~~~

## Entradas y salidas
- ['A:0:1', 'A:0:2'] → 1
- ['A:0:1', 'B:0:2'] → 2
- [] → 0
- ['X:1:3', 'X:1:3', 'X:2:9'] → 1

## Comprueba tu razonamiento
¿Qué dato evita preparar dos veces el mismo pedido incluso con otro offset?

<details><summary>Explicación tras intentarlo</summary>

La identidad de negocio del paquete es el pedido. Reenviar un evento puede cambiar su offset.

[Solución de referencia](solucion/Main.java)
</details>
