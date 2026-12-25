# R10 · Tres fallos consecutivos
El puente de Akkala · Avanzada · 16 min · 10.36.49

El mercado busca primero en Redis. Si falta la ruta, Resilience4j protege la consulta al servicio rutas. Con tres fallos de infraestructura en una ventana de tres llamadas, el circuito se abre. Un destino desconocido devuelve 404 y no cuenta como caída.

## Ensayo guiado
int fallos = 0; // El circuito empieza cerrado
fallos++; // Primera llamada fallida
fallos = 0; // Un éxito corta la racha en este modelo consecutivo

## Encargo
Simula un circuito inicialmente cerrado que se abre tras tres fallos seguidos. ok reinicia la racha solo mientras está cerrado. Devuelve OPEN o CLOSED.

Abre curso/37/R10/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar R10
python3 taller.py ejecutar R10 -- f f f ok
python3 taller.py pista R10 --nivel 1
python3 taller.py verificar R10
~~~

## Entradas y salidas
- ['f', 'f', 'f', 'ok'] → OPEN
- ['f', 'f', 'ok', 'f'] → CLOSED
- [] → CLOSED
- ['ok', 'f', 'f', 'f'] → OPEN

## Comprueba tu razonamiento
¿Por qué invalidar la ruta antes de probar la caída?

<details><summary>Explicación tras intentarlo</summary>

El estado abierto impide consultar el servicio. Una respuesta exitosa previa al umbral interrumpe la racha.

[Solución de referencia](solucion/Main.java)
</details>
