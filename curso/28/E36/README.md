# E36 · Despliegue gradual
Caravanas de Lurelin · Avanzada · 16 min · 10.36.49

Un canario recibe una fracción del tráfico. Se compara con el grupo estable antes de promover o revertir. Los cambios de datos deben seguir siendo compatibles.

## Ensayo guiado
int muestra = 600 * 5 / 100; // La versión candidata atiende 30 solicitudes
double tasa = 100.0 * 3 / muestra; // Tres errores equivalen al 10 % de la muestra

## Encargo
En una entrega gradual con porcentaje x, errores y por ciento y p95 z en ms, vuelve a 0 si errores >1 o p95 >300. Si cumple pasa de 5 a 25 o de 25 a 100.

Abre curso/28/E36/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E36
python3 taller.py ejecutar E36 -- 5 1 300
python3 taller.py pista E36 --nivel 1
python3 taller.py verificar E36
~~~

## Entradas y salidas
- ['5', '1', '300'] → 25
- ['25', '0', '100'] → 100
- ['25', '2', '100'] → 0
- ['5', '0', '301'] → 0

## Comprueba tu razonamiento
La versión nueva eleva errores del 1 al 8 %. ¿Qué haces?

<details><summary>Explicación tras intentarlo</summary>

Las dos señales se evalúan antes de ampliar el tráfico. Basta una degradación para detener la promoción.

[Solución de referencia](solucion/Main.java)
</details>
