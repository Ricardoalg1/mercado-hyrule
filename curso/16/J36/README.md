# J36 · Tomcat y Netty
Río Zora · Avanzada · 15 min · 10.36.49

MVC suele usar Tomcat con un modelo de petición por hilo. WebFlux puede ejecutarse sobre Reactor Netty o Tomcat. Bloquear el bucle de eventos perjudica a muchas conexiones.

## Ensayo guiado
var viaje = Mono.fromCallable(() -> leerMapa()); // Difiere una lectura bloqueante
viaje.subscribeOn(reactor.core.scheduler.Schedulers.boundedElastic()).subscribe(); // Ejecuta la lectura fuera del bucle de eventos

## Encargo
Cuenta cuántas llamadas JDBC deben salir del bucle de eventos. Cada argumento es una operación del flujo, en minúsculas.

Abre curso/16/J36/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J36
python3 taller.py ejecutar J36 -- jdbc cache jdbc
python3 taller.py pista J36 --nivel 1
python3 taller.py verificar J36
~~~

## Entradas y salidas
- ['jdbc', 'cache', 'jdbc'] → 2
- ['cache'] → 0
- [] → 0
- ['jdbc'] → 1

## Comprueba tu razonamiento
¿Qué operación evitarías en un hilo de eventos?

<details><summary>Explicación tras intentarlo</summary>

Envolver E/S bloqueante en un flujo no cambia el controlador. Aísla la operación o elige un controlador reactivo.

[Solución de referencia](solucion/Main.java)
</details>
