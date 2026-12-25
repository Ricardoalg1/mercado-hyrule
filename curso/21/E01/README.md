# E01 · Viaje de una petición
La ruta del escudo · Avanzada · 14 min · 10.36.49

La primera consulta del bazar puede requerir resolución DNS, conexión segura, procesamiento y descarga. Reutilizar la conexión cambia el coste del segundo viaje.

## Ensayo guiado
int ida = 12, cola = 4, proceso = 18, vuelta = 9; // Fases consecutivas en ms
int espera = ida + cola + proceso + vuelta; // El cliente espera 43 ms

## Encargo
Suma en milisegundos las fases consecutivas del viaje.

Abre curso/21/E01/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E01
python3 taller.py ejecutar E01 -- 15 40 90 5
python3 taller.py pista E01 --nivel 1
python3 taller.py verificar E01
~~~

## Entradas y salidas
- ['15', '40', '90', '5'] → 150
- [] → 0
- ['5', '10'] → 15
- ['0', '25', '0'] → 25

## Comprueba tu razonamiento
DNS 10 ms, conexión 40, servidor 80 y descarga 20 en serie. ¿Cuánto tarda?

<details><summary>Explicación tras intentarlo</summary>

Una petición espera cada fase previa. El camino paralelo se mediría por la última rama que termine.

[Solución de referencia](solucion/Main.java)
</details>
