# E25 · Límites de tráfico
Torres de vigilancia · Avanzada · 16 min · 10.36.49

Un token bucket admite ráfagas hasta agotar su reserva y repone permisos a una tasa fija. El límite debe aplicarse en la dimensión adecuada.

## Ensayo guiado
int tokens = 9, solicitudes = 12; // Llegadas simultáneas
int pasan = Math.min(tokens,solicitudes); // Entran 9
int rechazo = solicitudes - pasan; // Tres reciben 429

## Encargo
Recibes x permisos iniciales, y solicitudes y z permisos recargados antes de la ráfaga. Devuelve el número de rechazos.

Abre curso/25/E25/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E25
python3 taller.py ejecutar E25 -- 20 35 0
python3 taller.py pista E25 --nivel 1
python3 taller.py verificar E25
~~~

## Entradas y salidas
- ['20', '35', '0'] → 15
- ['2', '1', '0'] → 0
- ['0', '4', '1'] → 3
- ['5', '5', '0'] → 0

## Comprueba tu razonamiento
Hay 20 permisos y llegan 35 peticiones simultáneas sin recarga. ¿Cuántas quedan fuera?

<details><summary>Explicación tras intentarlo</summary>

Cada permiso sirve una solicitud. En esta ventana no se produce recarga durante la ráfaga.

[Solución de referencia](solucion/Main.java)
</details>
