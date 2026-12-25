# J47 · Tres formas de entrega
Astillero de Lurelin · Avanzada · 15 min · 10.36.49

Un JAR ejecutable arranca con java -jar. Un JAR completamente ejecutable de Boot 3.5 puede anteponer un script para Unix. Un archivo expandido separa su contenido en directorios.

## Ensayo guiado
String archivo = "BOOT-INF/classes/Mapa.class"; // Bytecode propio
boolean interno = archivo.startsWith("BOOT-INF/classes/"); // true, pertenece a la aplicación

## Encargo
Cuenta bibliotecas .jar dentro de BOOT-INF/lib/ en el listado de un ejecutable.

Abre curso/19/J47/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J47
python3 taller.py ejecutar J47 -- BOOT-INF/lib/a.jar app.jar
python3 taller.py pista J47 --nivel 1
python3 taller.py verificar J47
~~~

## Entradas y salidas
- ['BOOT-INF/lib/a.jar', 'app.jar'] → 1
- [] → 0
- ['BOOT-INF/lib/a.jar', 'BOOT-INF/lib/b.jar'] → 2
- ['BOOT-INF/lib/a.txt'] → 0

## Comprueba tu razonamiento
¿Qué modalidad puede afectar a herramientas que esperan un ZIP convencional?

<details><summary>Explicación tras intentarlo</summary>

Las clases de negocio y las bibliotecas se empaquetan en rutas distintas. Filtra directorio y extensión.

[Solución de referencia](solucion/Main.java)
</details>
