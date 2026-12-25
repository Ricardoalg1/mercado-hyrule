# E13 · Particiones
Archivo de la Ciudadela · Avanzada · 16 min · 10.36.49

El sharding distribuye claves entre almacenes. Particionar solo por aldea concentra toda la actividad de un gran festival en una partición.

## Ensayo guiado
int[] carga = {12,12,96}; // Peticiones por partición
int media = Arrays.stream(carga).sum()/3; // La media de 40 oculta la partición con 96

## Encargo
Cada argumento es una partición elegida para una venta. Informa el máximo de ventas acumuladas en una sola partición.

Abre curso/23/E13/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E13
python3 taller.py ejecutar E13 -- A A A B
python3 taller.py pista E13 --nivel 1
python3 taller.py verificar E13
~~~

## Entradas y salidas
- ['A', 'A', 'A', 'B'] → 3
- ['A', 'B'] → 1
- [] → 0
- ['B', 'B', 'A', 'A'] → 2

## Comprueba tu razonamiento
¿Qué indica una partición caliente?

<details><summary>Explicación tras intentarlo</summary>

Agrupa por destino y conserva el mayor recuento. La media ocultaría una partición saturada.

[Solución de referencia](solucion/Main.java)
</details>
