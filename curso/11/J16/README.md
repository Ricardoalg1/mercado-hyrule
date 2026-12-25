# J16 · Lecturas seguras
Mercado de la Ciudadela · Intermedia · 19 min · 10.36.49

GET representa una lectura. Una cotización muestra un precio sin reservar existencias y puede repetirse.

## Ensayo guiado
int precio = 6, reserva = 4; // Cuatro plazas libres
int total = 3 * precio; // La consulta devuelve 18
int otra = 3 * precio; // Repetirla mantiene cuatro plazas

## Encargo
Cotiza dos veces y muestra el segundo total y el stock original separados por /. Argumentos: stock, precio, unidades.

Abre curso/11/J16/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J16
python3 taller.py ejecutar J16 -- 2 30 2
python3 taller.py pista J16 --nivel 1
python3 taller.py verificar J16
~~~

## Entradas y salidas
- ['2', '30', '2'] → 60/2
- ['3', '9', '1'] → 9/3
- ['7', '2', '5'] → 10/7
- ['1', '3', '1'] → 3/1

## Comprueba tu razonamiento
¿Qué valor se conserva al consultar dos escudos por 60 rupias?

<details><summary>Explicación tras intentarlo</summary>

El cálculo de lectura solo combina precio y cantidad. La cantidad física cambia al reservar.

[Solución de referencia](solucion/Main.java)
</details>
