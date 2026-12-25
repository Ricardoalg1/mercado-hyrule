# F54 · Mensajería duradera
Atalaya del mercado · Intermedia · 22 min · 10.36.49

Si se necesita entrega fiable, guarda pedido y evento pendiente en una transacción. Un publicador independiente transmite el evento.

## Ensayo guiado
db.rollback(); // descarta las escrituras sin confirmar

## Encargo
Simula una transacción de pedido y evento en H2. Confirma solo con ok y cuenta eventos publicados.

Abre curso/48/F54/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F54
python3 taller.py ejecutar F54 -- ok
python3 taller.py pista F54 --nivel 1
python3 taller.py verificar F54
~~~

## Entradas y salidas
- ['ok'] → 1
- ['fallo'] → 0
- ['cancelado'] → 0

## Comprueba tu razonamiento
Si el publicador falla después de enviar y antes de marcar, ¿qué debe tolerar el receptor?

<details><summary>Explicación tras intentarlo</summary>

Ambos cambios viven en la misma transacción y comparten destino. Procesar por identificador ayuda a deduplicar. El laboratorio base usa eventos locales y no incluye un agente de mensajería.

[Solución de referencia](solucion/Main.java)
</details>
