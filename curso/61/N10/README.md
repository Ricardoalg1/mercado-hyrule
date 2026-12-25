# N10 · Archivos de la caravana
Bosque Kolog · Intermedia · 17 min · 10.36.49

Files permite leer y escribir usando objetos Path. Un try con finally garantiza la limpieza del archivo temporal si ocurre una excepción. Para archivos grandes usa un lector por líneas.

## Ensayo guiado
Files.writeString(ruta,"hola"); // un texto UTF-8

## Encargo
Escribe un artículo por línea en el archivo temporal y cuenta las líneas que se recuperan.

Abre curso/61/N10/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N10
python3 taller.py ejecutar N10 -- arco 'té'
python3 taller.py pista N10 --nivel 1
python3 taller.py verificar N10
~~~

## Entradas y salidas
- ['arco', 'té'] → 2
- [] → 0
- ['pan'] → 1

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['arco', 'té']?

<details><summary>Explicación tras intentarlo</summary>

Files.write admite una colección de textos y agrega sus separadores de línea. Files permite leer y escribir usando objetos Path. Un try con finally garantiza la limpieza del archivo temporal si ocurre una excepción. Para archivos grandes usa un lector por líneas.

[Solución de referencia](solucion/Main.java)
</details>
