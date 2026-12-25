# E23 · Tiempo real
Mensajeros de Hyrule · Avanzada · 15 min · 10.36.49

SSE mantiene un canal de eventos del servidor al cliente por HTTP. WebSocket permite comunicación en ambos sentidos. El sondeo añade consultas periódicas.

## Ensayo guiado
id: 17 // Identificador de un evento SSE
data: tarifa=6 // Contenido de la actualización
Last-Event-ID: 17 // En la reconexión, el servidor busca los eventos posteriores

## Encargo
Devuelve los IDs pendientes tras el último mensaje confirmado x y hasta el más reciente y inclusive.

Abre curso/24/E23/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E23
python3 taller.py ejecutar E23 -- 7 10
python3 taller.py pista E23 --nivel 1
python3 taller.py verificar E23
~~~

## Entradas y salidas
- ['7', '10'] → [8, 9, 10]
- ['4', '4'] → []
- ['0', '1'] → [1]
- ['12', '14'] → [13, 14]

## Comprueba tu razonamiento
Un tablero solo recibe precios y debe reconectar con el último ID. ¿Qué opción HTTP encaja directamente?

<details><summary>Explicación tras intentarlo</summary>

La reanudación comienza después del ID ya confirmado. Un intervalo vacío no requiere nuevos envíos.

[Solución de referencia](solucion/Main.java)
</details>
