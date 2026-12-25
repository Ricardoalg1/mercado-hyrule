# R04 · La venta pendiente
El registro de ventas de Hatelia · Avanzada · 18 min · 10.36.49

La caja guarda la venta y una fila Salida dentro de la misma transacción que descuenta el producto. Un publicador lee las filas pendientes y espera la confirmación de Kafka. Así una interrupción entre el descuento y el envío deja trabajo recuperable.

## Ensayo guiado
var cola = new LinkedHashSet<String>(); // Simula entregas pendientes
cola.add("compra-8"); // Un fallo deja la operación registrada
cola.remove("compra-8"); // Se retira al confirmar el envío

## Encargo
Mantén la bandeja de salida. +id guarda un evento de venta y -id confirma publicación en Kafka. Imprime pendientes en orden de alta sin duplicados.

Abre curso/35/R04/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar R04
python3 taller.py ejecutar R04 -- +8 +2 -8
python3 taller.py pista R04 --nivel 1
python3 taller.py verificar R04
~~~

## Entradas y salidas
- ['+8', '+2', '-8'] → [2]
- ['+1', '+1'] → [1]
- ['+2', '-2'] → []
- ['+8', '+3'] → [8, 3]

## Comprueba tu razonamiento
Si Kafka está detenido al confirmar la compra, ¿dónde queda la tarea?

<details><summary>Explicación tras intentarlo</summary>

El identificador estable conserva la relación con la venta. Espera la confirmación antes de retirar trabajo pendiente.

[Solución de referencia](solucion/Main.java)
</details>
