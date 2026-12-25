# J35 · Uno o muchos
Río Zora · Avanzada · 16 min · 10.36.49

Mono representa cero o un resultado y Flux admite varios. Un flujo frío se activa al suscribirse y puede repetir trabajo con cada suscripción.

## Ensayo guiado
var flujo = Flux.just(3,0,6); // Emite tres cantidades
var doble = flujo.map(n -> n*2); // Prepara la transformación sin ejecutarla
doble.subscribe(System.out::println); // Imprime 6, 0 y 12

## Encargo
Transforma el flujo de demandas en una lista de atendidas con capacidad de 80 por turno. Usa Flux y conserva los ceros.

Abre curso/16/J35/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J35
python3 taller.py ejecutar J35 -- 90 0 40
python3 taller.py pista J35 --nivel 1
python3 taller.py verificar J35
~~~

## Entradas y salidas
- ['90', '0', '40'] → [80, 0, 40]
- [] → []
- ['1', '2'] → [1, 2]
- ['82'] → [80]

## Comprueba tu razonamiento
¿Qué tipo conserva una secuencia de balances por turno?

<details><summary>Explicación tras intentarlo</summary>

map produce una señal por entrada. Al final de esta consola se espera un único resultado. No bloquees un bucle de eventos.

[Solución de referencia](solucion/Main.java)
</details>
