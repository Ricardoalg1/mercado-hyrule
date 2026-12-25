# D03 · Un pedido de prueba
El puesto de Kakariko · Avanzada · 16 min · 10.36.49

La contraseña de laboratorio permite obtener un pase temporal. Angular lo mantiene en memoria y lo envía a las rutas del catálogo. Los servicios internos reciben solo datos de la operación.

## Ensayo guiado
String id = "venta-17"; // Identifica la primera operación
var procesadas = new HashSet<>(List.of(id)); // Simula el registro confirmado
boolean nueva = procesadas.add(id); // false al repetir la operación

## Encargo
Emite stock restante/total para x existencias, y precio y z unidades solicitadas. Devuelve rechazado si z es cero o supera el stock.

Abre curso/30/D03/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar D03
python3 taller.py ejecutar D03 -- 3 16 1
python3 taller.py pista D03 --nivel 1
python3 taller.py verificar D03
~~~

## Entradas y salidas
- ['3', '16', '1'] → 2/16
- ['2', '16', '2'] → 0/32
- ['2', '16', '3'] → rechazado
- ['3', '7', '0'] → rechazado

## Comprueba tu razonamiento
¿Dónde se descuenta el stock de la tienda?

<details><summary>Explicación tras intentarlo</summary>

El precio se multiplica por las unidades aceptadas. Una solicitud inválida debe salir antes de cambiar el inventario.

[Solución de referencia](solucion/Main.java)
</details>
