# J19 · Una fuente de datos
Archivo de Akkala · Intermedia · 25 min · 10.36.49

Con el controlador JDBC y una base embebida compatibles, Boot puede construir un DataSource. El repositorio recibe conexiones de un conjunto limitado.

## Ensayo guiado
var c = java.sql.DriverManager.getConnection("jdbc:h2:mem:posada"); // Abre una base temporal
c.createStatement().execute("CREATE TABLE cama(id INT)"); // La tabla existe mientras viva la conexión
c.close(); // La última conexión cierra esta base sin persistencia

## Encargo
Abre una segunda conexión a la misma base H2 en memoria mientras sigue viva la primera e imprime el stock de 73.

Abre curso/12/J19/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J19
python3 taller.py ejecutar J19 -- 4
python3 taller.py pista J19 --nivel 1
python3 taller.py verificar J19
~~~

## Entradas y salidas
- ['4'] → 4
- ['0'] → 0
- ['12'] → 12
- ['2'] → 2

## Comprueba tu razonamiento
¿Qué guarda el laboratorio al detener H2 en memoria con create-drop?

<details><summary>Explicación tras intentarlo</summary>

La URL incluye el nombre de la base en memoria. Una base con otro nombre no tendría esa tabla. Al cerrar la última conexión desaparece por defecto.

[Solución de referencia](solucion/Main.java)
</details>
