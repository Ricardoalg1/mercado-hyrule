# E37 · Del plano al detalle
Consejo de Hyrule · Avanzada · 15 min · 10.36.49

El diseño de alto nivel reparte responsabilidades. El de bajo nivel define interfaces, estructuras e invariantes dentro de un componente.

## Ensayo guiado
BEGIN // Inicia la unidad de trabajo
INSERT INTO recibos(id) VALUES (5) // Registra la compra
INSERT INTO pendientes(id) VALUES (5) // Registra el aviso por enviar
COMMIT // Ambos registros se hacen duraderos juntos

## Encargo
Verifica la frontera de una transacción. Acepta solo secuencias que empiecen en BEGIN, incluyan stock y recibo y terminen en COMMIT.

Abre curso/29/E37/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E37
python3 taller.py ejecutar E37 -- BEGIN stock recibo COMMIT
python3 taller.py pista E37 --nivel 1
python3 taller.py verificar E37
~~~

## Entradas y salidas
- ['BEGIN', 'stock', 'recibo', 'COMMIT'] → true
- ['BEGIN', 'stock', 'COMMIT'] → false
- ['stock', 'BEGIN', 'recibo', 'COMMIT'] → false
- ['BEGIN', 'recibo', 'stock', 'COMMIT'] → true

## Comprueba tu razonamiento
¿Qué decisión corresponde al detalle interno de Lote?

<details><summary>Explicación tras intentarlo</summary>

Esta traza representa una transacción única. El descuento y el comprobante necesitan el mismo resultado de confirmación.

[Solución de referencia](solucion/Main.java)
</details>
