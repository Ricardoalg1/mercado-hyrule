# F56 · La petición completa
Prueba de la ciudadela · Intermedia · 23 min · 10.36.49

La prueba debe atravesar filtros, conversión del cuerpo, controlador y persistencia. Comprueba también la dirección del nuevo recurso.

## Ensayo guiado
status().isOk() // exigiría 200

## Encargo
Usa el matcher de MockMvc para verificar que el código recibido indique creación (201).

Abre curso/49/F56/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F56
python3 taller.py ejecutar F56 -- 201
python3 taller.py pista F56 --nivel 1
python3 taller.py verificar F56
~~~

## Entradas y salidas
- ['201'] → pasa
- ['200'] → falla
- ['409'] → falla

## Comprueba tu razonamiento
¿Qué comprobación exige HTTP 201?

<details><summary>Explicación tras intentarlo</summary>

El matcher comprueba el estado de una respuesta controlada. Mockito sustituye el resultado real del controlador. Una respuesta 200 no prueba que se creó un pedido nuevo. Comprueba Location y el total del recibo.

[Solución de referencia](solucion/Main.java)
</details>
