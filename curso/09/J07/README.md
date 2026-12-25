# J07 · Starters y versiones
Forja de Goron · Intermedia · 16 min · 10.36.49

Un starter agrupa dependencias para una capacidad. La gestión de versiones del proyecto padre mantiene combinaciones compatibles. Son responsabilidades distintas.

## Ensayo guiado
var tipo = Class.forName("java.util.ArrayList"); // La JVM encuentra la clase de listas
String nombre = tipo.getSimpleName(); // Devuelve ArrayList sin su paquete

## Encargo
Averigua si el classpath contiene el componente web indicado por su nombre de clase completo. Imprime true o false.

Abre curso/09/J07/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J07
python3 taller.py ejecutar J07 -- org.apache.catalina.startup.Tomcat
python3 taller.py pista J07 --nivel 1
python3 taller.py verificar J07
~~~

## Entradas y salidas
- ['org.apache.catalina.startup.Tomcat'] → true
- ['no.existe.Portal'] → false
- ['org.springframework.web.servlet.DispatcherServlet'] → true
- ['java.lang.String'] → true

## Comprueba tu razonamiento
¿Qué incorpora la pila MVC al puesto?

<details><summary>Explicación tras intentarlo</summary>

Un starter incorpora dependencias transitivas. El cargador busca la clase en todos los archivos disponibles sin arrancar Tomcat.

[Solución de referencia](solucion/Main.java)
</details>
