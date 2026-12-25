# J38 · Plantillas y RSocket
Río Zora · Avanzada · 15 min · 10.36.49

Thymeleaf puede consumir datos por bloques con ReactiveDataDriverContextVariable en WebFlux. RSocket ofrece interacciones entre servicios con distintos patrones de respuesta.

## Ensayo guiado
Flux.range(5,8).take(2).subscribe(System.out::println); // De 5 a 12 solo llegan 5 y 6. La fuente recibe la cancelación

## Encargo
Cancela la suscripción tras tres señales. Muestra la lista recibida aunque el flujo sea más corto.

Abre curso/16/J38/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J38
python3 taller.py ejecutar J38 -- A B C D
python3 taller.py pista J38 --nivel 1
python3 taller.py verificar J38
~~~

## Entradas y salidas
- ['A', 'B', 'C', 'D'] → [A, B, C]
- [] → []
- ['X'] → [X]
- ['1', '2', '3'] → [1, 2, 3]

## Comprueba tu razonamiento
Una región envía una consulta y espera muchos balances. ¿Qué patrón de RSocket encaja?

<details><summary>Explicación tras intentarlo</summary>

El consumidor acota la secuencia. Cuando alcanza el límite, take cancela la suscripción aguas arriba.

[Solución de referencia](solucion/Main.java)
</details>
