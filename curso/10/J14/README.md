# J14 · Del IDE al proceso
Laboratorio de Hatelia · Intermedia · 18 min · 10.36.49

El método main delega el arranque a SpringApplication. El IDE puede añadir perfiles, argumentos o variables que no existen en la terminal.

## Ensayo guiado
String opcion = "--puerto=8081"; // La clave y el valor llegan juntos
String[] partes = opcion.split("=",2); // Quedan --puerto y 8081
int puerto = Integer.parseInt(partes[1]); // Se interpreta 8081 como número

## Encargo
Lee catalogo.nombre de los argumentos --clave=valor de Spring o usa Kakariko si falta.

Abre curso/10/J14/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J14
python3 taller.py ejecutar J14 -- --catalogo.nombre=Tarrey
python3 taller.py pista J14 --nivel 1
python3 taller.py verificar J14
~~~

## Entradas y salidas
- ['--catalogo.nombre=Tarrey'] → Tarrey
- [] → Kakariko
- ['--debug=true'] → Kakariko
- ['--catalogo.nombre=Orni'] → Orni

## Comprueba tu razonamiento
El cartel cambia al lanzar el JAR. ¿Qué comparas?

<details><summary>Explicación tras intentarlo</summary>

Spring separa opciones por nombre. Consultar una clave precisa evita depender de la posición de cada opción.

[Solución de referencia](solucion/Main.java)
</details>
