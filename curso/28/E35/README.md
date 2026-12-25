# E35 · Contratos y carga
Caravanas de Lurelin · Avanzada · 16 min · 10.36.49

Una prueba de contrato comprueba mensajes compatibles. Una prueba de carga identifica saturación bajo un patrón de tráfico. Una no sustituye a la otra.

## Ensayo guiado
int rps = 40, segundos = 30; // Carga objetivo y duración
int intentos = rps * segundos; // Prepara 1200 solicitudes en un entorno aislado

## Encargo
Ignora las primeras x mediciones de calentamiento y cuenta las posteriores que exceden y milisegundos.

Abre curso/28/E35/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E35
python3 taller.py ejecutar E35 -- 1 90 500 80 91
python3 taller.py pista E35 --nivel 1
python3 taller.py verificar E35
~~~

## Entradas y salidas
- ['1', '90', '500', '80', '91'] → 1
- ['0', '10', '10', '11'] → 1
- ['2', '10', '20', '30'] → 0
- ['0', '5', '9', '8'] → 2

## Comprueba tu razonamiento
¿Qué prueba permite observar el p95 con 240 solicitudes por segundo?

<details><summary>Explicación tras intentarlo</summary>

Descarta primero las dos opciones y luego las muestras de calentamiento. Un valor igual al umbral todavía cumple.

[Solución de referencia](solucion/Main.java)
</details>
