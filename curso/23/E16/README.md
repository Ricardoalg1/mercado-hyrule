# E16 · CAP y consistencia
Archivo de la Ciudadela · Avanzada · 15 min · 10.36.49

Durante una partición de red, dos regiones desconectadas no pueden prometer a la vez disponibilidad de todas las operaciones y una visión linealizable de una sola unidad.

## Ensayo guiado
boolean conectado = false; // La torre perdió el enlace con inventario
String accion = conectado ? "vender" : "aplazar"; // Sin autoridad se aplaza el descuento

## Encargo
Para una operación y la presencia de autoridad (1 o 0 en segundo argumento), permite siempre leer y exige autoridad para reservar. Imprime true o false.

Abre curso/23/E16/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E16
python3 taller.py ejecutar E16 -- leer 0
python3 taller.py pista E16 --nivel 1
python3 taller.py verificar E16
~~~

## Entradas y salidas
- ['leer', '0'] → true
- ['reservar', '0'] → false
- ['reservar', '1'] → true
- ['leer', '1'] → true

## Comprueba tu razonamiento
¿Qué priorizas para evitar dos ventas del último escudo sin cuotas regionales?

<details><summary>Explicación tras intentarlo</summary>

Con red dividida, una lectura de catálogo puede tolerar retraso. Reservar la última unidad exige coordinación.

[Solución de referencia](solucion/Main.java)
</details>
