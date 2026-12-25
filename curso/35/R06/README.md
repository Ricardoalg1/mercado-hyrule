# R06 · La espera del despacho
El registro de ventas de Hatelia · Avanzada · 15 min · 10.36.49

El grupo despachos-v1 recuerda la siguiente posición que debe procesar. LAG mide la distancia entre esa posición confirmada y el final del registro. Si despacho se detiene, el mercado aún puede publicar.

## Ensayo guiado
long siguiente = 8, finalExclusivo = 11; // El consumidor espera el registro 8
long retraso = finalExclusivo - siguiente; // Quedan tres registros, 8, 9 y 10

## Encargo
Calcula lag de Kafka con offset final exclusivo x y siguiente offset confirmado y. Responde fuera si el confirmado supera al final.

Abre curso/35/R06/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar R06
python3 taller.py ejecutar R06 -- 9 7
python3 taller.py pista R06 --nivel 1
python3 taller.py verificar R06
~~~

## Entradas y salidas
- ['9', '7'] → 2
- ['5', '5'] → 0
- ['1', '2'] → fuera
- ['12', '0'] → 12

## Comprueba tu razonamiento
¿Qué debería ocurrir con el retraso al volver despacho y procesar las ventas?

<details><summary>Explicación tras intentarlo</summary>

El offset confirmado apunta al siguiente registro pendiente. Ambos límites ya se expresan como posiciones exclusivas.

[Solución de referencia](solucion/Main.java)
</details>
