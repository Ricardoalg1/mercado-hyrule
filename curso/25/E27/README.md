# E27 · Observabilidad
Torres de vigilancia · Avanzada · 15 min · 10.36.49

Métricas muestran tendencias, trazas separan el tiempo por salto y logs aportan eventos concretos. Un ID de pedido como etiqueta de métrica genera cardinalidad elevada.

## Ensayo guiado
int errores = 8, solicitudes = 400; // Una ventana de observación
double porcentaje = 100.0 * errores / solicitudes; // El 2 % de peticiones falló

## Encargo
Calcula p95 de una serie no vacía de milisegundos por rango más cercano. Usa el elemento de posición techo(0.95 × n) contada desde uno.

Abre curso/25/E27/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E27
python3 taller.py ejecutar E27 -- 5 30 10
python3 taller.py pista E27 --nivel 1
python3 taller.py verificar E27
~~~

## Entradas y salidas
- ['5', '30', '10'] → 30
- ['7'] → 7
- ['20', '19', '18', '17', '16', '15', '14', '13', '12', '11', '10', '9', '8', '7', '6', '5', '4', '3', '2', '1'] → 19
- ['100', '2'] → 100

## Comprueba tu razonamiento
¿Dónde localizas qué tramo consume 800 ms en una sola reserva?

<details><summary>Explicación tras intentarlo</summary>

Ordena antes de calcular el rango y resta una unidad al convertir la posición en índice.

[Solución de referencia](solucion/Main.java)
</details>
