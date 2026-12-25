# J12 · Java y Kotlin
Laboratorio de Hatelia · Intermedia · 15 min · 10.36.49

Ambos lenguajes producen bytecode para la JVM. Kotlin distingue tipos anulables y declara clases finales por defecto. Los proxies por subclase necesitan poder extenderlas.

## Ensayo guiado
String nombre = null; // Falta el nombre de la posada
String cartel = Optional.ofNullable(nombre).orElse("Libre"); // Usa Libre para la ausencia

## Encargo
Simula el tipo anulable del recibo. Convierte el marcador - en ausencia y muestra pendiente o el nombre presente.

Abre curso/10/J12/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J12
python3 taller.py ejecutar J12 -- -
python3 taller.py pista J12 --nivel 1
python3 taller.py verificar J12
~~~

## Entradas y salidas
- ['-'] → pendiente
- ['Zelda'] → Zelda
- ['Link'] → Link
- ['Impa'] → Impa

## Comprueba tu razonamiento
¿Qué ayuda a abrir clases Spring elegibles en Kotlin?

<details><summary>Explicación tras intentarlo</summary>

Un recibo previo al cobro puede carecer de comprador. Optional distingue la ausencia de un nombre existente.

[Solución de referencia](solucion/Main.java)
</details>
