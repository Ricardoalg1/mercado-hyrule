# R11 · El guardia del puente
El puente de Akkala · Avanzada · 14 min · 10.36.49

En estado OPEN una llamada que necesita el grafo falla de inmediato. Pasados diez segundos, la siguiente solicitud puede sondear el camino en HALF_OPEN. Si funciona, el circuito vuelve a CLOSED.

## Ensayo guiado
int apertura = 20, espera = 10; // Cronómetro del circuito en segundos
boolean sondeo = 31 >= apertura+espera; // Tras esperar, permite un sondeo

## Encargo
Un circuito abre tras tres fallos, sin recuperación durante la ráfaga. De x solicitudes fallidas, calcula cuántas rechazó sin contactar rutas.

Abre curso/37/R11/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar R11
python3 taller.py ejecutar R11 -- 4
python3 taller.py pista R11 --nivel 1
python3 taller.py verificar R11
~~~

## Entradas y salidas
- ['4'] → 1
- ['2'] → 0
- ['3'] → 0
- ['9'] → 6

## Comprueba tu razonamiento
¿Qué permite volver a CLOSED en este taller?

<details><summary>Explicación tras intentarlo</summary>

Las primeras tres solicitudes llegan al servicio y generan el fallo. Las siguientes se rechazan localmente.

[Solución de referencia](solucion/Main.java)
</details>
