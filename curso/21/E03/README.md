# E03 · Cuentas de la feria
La ruta del escudo · Avanzada · 15 min · 10.36.49

Para dimensionar hay que separar promedios, picos y crecimiento. Un día tiene 86 400 segundos y el tráfico de Kakariko se concentra al atardecer.

## Ensayo guiado
int total = 7200; // Solicitudes recibidas en dos minutos
int media = total / 120; // Son 60 por segundo
int maximo = 4 * media; // Pico estimado de 240 por segundo

## Encargo
Dimensiona la tasa punta para x solicitudes diarias y multiplicador y. Redondea el resultado hacia arriba.

Abre curso/21/E03/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E03
python3 taller.py ejecutar E03 -- 8640000 3
python3 taller.py pista E03 --nivel 1
python3 taller.py verificar E03
~~~

## Entradas y salidas
- ['8640000', '3'] → 300
- ['1', '1'] → 1
- ['0', '4'] → 0
- ['43200', '3'] → 2

## Comprueba tu razonamiento
8 640 000 consultas al día con pico triple del promedio. ¿Qué tasa de pico usas?

<details><summary>Explicación tras intentarlo</summary>

Convierte el día a segundos y evita truncar antes de aplicar el multiplicador.

[Solución de referencia](solucion/Main.java)
</details>
