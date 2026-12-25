# D12 · Entrega tras una caída
La caja de Tarrey · Avanzada · 15 min · 10.36.49

El descuento y la entrega pendiente se escriben juntos en H2. El publicador intenta guardar el comprobante en MongoDB y lo marca como entregado tras la confirmación. La lectura puede devolver 202 mientras espera.

## Ensayo guiado
int pendientes = 3; // Tres documentos esperan confirmación
int guardados = 2; // Solo se confirman dos
pendientes -= guardados; // El tercero sigue disponible para reintento

## Encargo
Un recibo pendiente se reintenta en cada turno. Devuelve el índice desde uno del primer turno disponible (ok) o pendiente si todos fallan.

Abre curso/33/D12/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar D12
python3 taller.py ejecutar D12 -- caida caida ok ok
python3 taller.py pista D12 --nivel 1
python3 taller.py verificar D12
~~~

## Entradas y salidas
- ['caida', 'caida', 'ok', 'ok'] → 3
- ['ok'] → 1
- ['caida'] → pendiente
- [] → pendiente

## Comprueba tu razonamiento
¿Qué evita perder la entrega cuando el servicio de recibos se detiene?

<details><summary>Explicación tras intentarlo</summary>

La entrega permanece en la bandeja hasta que el servicio confirma. Detén los reintentos al obtener la primera confirmación.

[Solución de referencia](solucion/Main.java)
</details>
