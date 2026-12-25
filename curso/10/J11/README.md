# J11 · Maven frente a Gradle
Laboratorio de Hatelia · Intermedia · 14 min · 10.36.49

Maven organiza fases de un ciclo de vida. Gradle construye un grafo de tareas. Los wrappers fijan la herramienta para el equipo.

## Ensayo guiado
mvn -DskipTests package // Compila y empaqueta en target sin ejecutar pruebas
jar tf target/laboratorio-hyrule-1.0.0.jar // Lista el contenido para localizar las clases y dependencias

## Encargo
Cuenta cuántas tareas de empaquetado aparecen en una bitácora combinada de Maven y Gradle. Cuenta package y bootJar.

Abre curso/10/J11/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J11
python3 taller.py ejecutar J11 -- test package bootJar
python3 taller.py pista J11 --nivel 1
python3 taller.py verificar J11
~~~

## Entradas y salidas
- ['test', 'package', 'bootJar'] → 2
- ['help', 'clean'] → 0
- ['bootJar'] → 1
- ['compile', 'test', 'package'] → 1

## Comprueba tu razonamiento
¿Qué pareja crea el ejecutable de Boot con sus plugins configurados?

<details><summary>Explicación tras intentarlo</summary>

Filtra el nombre de la tarea completa. Compilar prepara las clases y las tareas indicadas construyen el archivo.

[Solución de referencia](solucion/Main.java)
</details>
