# N04 · Strings y sellos
Torre de la Meseta · Inicial · 13 min · 10.36.49

String es inmutable. Sus métodos de transformación devuelven otro texto. Para identificadores técnicos usa Locale.ROOT y evita que el idioma del sistema cambie una comparación.

## Ensayo guiado
String tecla="K";
String normal=tecla.toLowerCase(Locale.ROOT); // k

## Encargo
Convierte el sello a mayúsculas con una política estable y conserva el original separado por un espacio.

Abre curso/60/N04/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N04
python3 taller.py ejecutar N04 -- link
python3 taller.py pista N04 --nivel 1
python3 taller.py verificar N04
~~~

## Entradas y salidas
- ['link'] → LINK link
- ['Árbol'] → ÁRBOL Árbol
- ['ID'] → ID ID

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['link']?

<details><summary>Explicación tras intentarlo</summary>

Si ignoras el resultado de la transformación sigues leyendo el texto original. String es inmutable. Sus métodos de transformación devuelven otro texto. Para identificadores técnicos usa Locale.ROOT y evita que el idioma del sistema cambie una comparación.

[Solución de referencia](solucion/Main.java)
</details>
