# N24 · Anotaciones y reflexión
Laboratorio de Akkala · Avanzada · 19 min · 10.36.49

Las anotaciones guardan metadatos. La retención RUNTIME permite leerlos mediante reflexión cuando se ejecuta la JVM. Limita la inspección a tipos conocidos para no depender de nombres arbitrarios de clase.

## Ensayo guiado
String.class.getSimpleName() // String

## Encargo
Declara que la marca Oferta debe estar disponible en ejecución. Imprime el descuento del campo indicado o cero si falta.

Abre curso/64/N24/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N24
python3 taller.py ejecutar N24 -- arco
python3 taller.py pista N24 --nivel 1
python3 taller.py verificar N24
~~~

## Entradas y salidas
- ['arco'] → 10
- ['pan'] → 5
- ['sal'] → 0

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['arco']?

<details><summary>Explicación tras intentarlo</summary>

La retención predeterminada conserva la marca en el bytecode sin exponerla por reflexión. Las anotaciones guardan metadatos. La retención RUNTIME permite leerlos mediante reflexión cuando se ejecuta la JVM. Limita la inspección a tipos conocidos para no depender de nombres arbitrarios de clase.

[Solución de referencia](solucion/Main.java)
</details>
