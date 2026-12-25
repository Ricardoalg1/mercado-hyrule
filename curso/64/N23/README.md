# N23 · Concurrencia con CompletableFuture
Laboratorio de Akkala · Avanzada · 15 min · 10.36.49

supplyAsync ejecuta un proveedor en otro hilo. thenApply transforma el resultado al estar disponible y join espera al final. Evita bloquear dentro de cada transformación.

## Ensayo guiado
CompletableFuture.completedFuture(5).thenApply(n -> n-1).join() // 4

## Encargo
Duplica en una etapa asíncrona el precio recibido y suma después 3 de transporte.

Abre curso/64/N23/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N23
python3 taller.py ejecutar N23 -- 2
python3 taller.py pista N23 --nivel 1
python3 taller.py verificar N23
~~~

## Entradas y salidas
- ['2'] → 7
- ['15'] → 33
- ['0'] → 3

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['2']?

<details><summary>Explicación tras intentarlo</summary>

La etapa debe devolver el importe nuevo. El resultado se recoge al final. supplyAsync ejecuta un proveedor en otro hilo. thenApply transforma el resultado al estar disponible y join espera al final. Evita bloquear dentro de cada transformación.

[Solución de referencia](solucion/Main.java)
</details>
