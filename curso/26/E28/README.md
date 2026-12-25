# E28 · Monolito modular
Red de aldeas · Avanzada · 14 min · 10.36.49

Un módulo puede imponer límites sin una red interna. Extraer un servicio permite desplegarlo por separado a cambio de fallos parciales y nuevos contratos.

## Ensayo guiado
interface Avisos { void publicar(String id); } // El dominio define un puerto
Avisos local = id -> System.out.println(id); // Adaptador de consola
local.publicar("viaje-7"); // El dominio solo necesita el contrato

## Encargo
Aplica el contrato entre inventario y avisos. Solo emite un aviso por cada evento VentaConfirmada. Cuenta avisos.

Abre curso/26/E28/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E28
python3 taller.py ejecutar E28 -- VentaConfirmada Fallo
python3 taller.py pista E28 --nivel 1
python3 taller.py verificar E28
~~~

## Entradas y salidas
- ['VentaConfirmada', 'Fallo'] → 1
- [] → 0
- ['Reserva'] → 0
- ['VentaConfirmada', 'VentaConfirmada'] → 2

## Comprueba tu razonamiento
¿Qué justifica mejor separar avisos del inventario?

<details><summary>Explicación tras intentarlo</summary>

Una suscripción selecciona hechos del dominio por su tipo sin depender de las tablas internas.

[Solución de referencia](solucion/Main.java)
</details>
