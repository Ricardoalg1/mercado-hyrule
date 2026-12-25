# F10 · El precio de la poción
El laboratorio de Hatelia · Intermedia · 17 min · 10.36.49

Una clase @Service contiene las reglas de negocio. Si el controlador tiene un solo constructor, Spring lo usa para entregarle el servicio registrado.

## Ensayo guiado
this.reloj=reloj; // enlaza el campo con el argumento

## Encargo
Inyecta el servicio Precios en el constructor de Mercado. Lee el importe recibido.

Abre curso/41/F10/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F10
python3 taller.py ejecutar F10 -- 25
python3 taller.py pista F10 --nivel 1
python3 taller.py verificar F10
~~~

## Entradas y salidas
- ['25'] → 25
- ['8'] → 8
- ['0'] → 0

## Comprueba tu razonamiento
¿Dónde recibe Market el servicio?

<details><summary>Explicación tras intentarlo</summary>

Guarda el objeto entregado por el constructor. Spring crea Prices y lo pasa al constructor de Market. Así puedes probar Market con otra instancia de Prices.

[Solución de referencia](solucion/Main.java)
</details>
