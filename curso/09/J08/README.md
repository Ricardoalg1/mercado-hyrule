# J08 · El JAR del mercader
Forja de Goron · Intermedia · 14 min · 10.36.49

El empaquetado de Boot incluye las clases del proyecto y sus dependencias anidadas. El lanzador recurre al manifiesto para arrancar la aplicación.

## Ensayo guiado
String paquete = "viaje.zora"; // Agrupa las clases
String ruta = paquete.replace('.', '/'); // Dentro del archivo se usa viaje/zora
String ficha = ruta + "/Mapa.class"; // Señala el bytecode de Mapa

## Encargo
Dada una clase Java con paquete, genera su ruta en un JAR ejecutable de Spring Boot.

Abre curso/09/J08/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J08
python3 taller.py ejecutar J08 -- dev.hyrule.App
python3 taller.py pista J08 --nivel 1
python3 taller.py verificar J08
~~~

## Entradas y salidas
- ['dev.hyrule.App'] → BOOT-INF/classes/dev/hyrule/App.class
- ['Main'] → BOOT-INF/classes/Main.class
- ['a.b.C'] → BOOT-INF/classes/a/b/C.class
- ['z.X'] → BOOT-INF/classes/z/X.class

## Comprueba tu razonamiento
¿Qué fase del plugin transforma el JAR ordinario?

<details><summary>Explicación tras intentarlo</summary>

Dentro de BOOT-INF/classes cada punto separa un directorio. La extensión del bytecode es .class.

[Solución de referencia](solucion/Main.java)
</details>
