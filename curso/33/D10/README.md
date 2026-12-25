# D10 · Documento histórico
La caja de Tarrey · Avanzada · 17 min · 10.36.49

Cada recibo contiene nombre, unidades, total y ruta tal como se confirmaron. El campo _id relaciona el documento con el identificador del pedido.

## Ensayo guiado
db.ejemplo.insertOne({_id:8, precio:4, unidades:3}) // Fotografía la tarifa de la compra
db.ejemplo.findOne({_id:8}) // La lectura mantiene el precio registrado

## Encargo
Serializa con Jackson un documento histórico con unidades y total. Recibes unidades x, precio pactado y y precio posterior z. Conserva el orden de los campos.

Abre curso/33/D10/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar D10
python3 taller.py ejecutar D10 -- 2 16 20
python3 taller.py pista D10 --nivel 1
python3 taller.py verificar D10
~~~

## Entradas y salidas
- ['2', '16', '20'] → {"unidades":2,"total":32}
- ['1', '7', '8'] → {"unidades":1,"total":7}
- ['3', '8', '8'] → {"unidades":3,"total":24}
- ['4', '2', '6'] → {"unidades":4,"total":8}

## Comprueba tu razonamiento
¿Qué importe debe conservar el recibo de dos elixires de 16 aunque el precio cambie a 20?

<details><summary>Explicación tras intentarlo</summary>

La representación persistida refleja el acuerdo del momento del pedido. JSON conserva nombres estructurados en lugar de un texto para el usuario.

[Solución de referencia](solucion/Main.java)
</details>
