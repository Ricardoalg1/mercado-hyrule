# N02 · Entrada, conversión y división
Torre de la Meseta · Inicial · 14 min · 10.36.49

Una división entre dos int descarta la parte fraccionaria antes de asignar el resultado. La conversión a double de un operando promueve al otro. Usa decimales si quieres repartir unidades divisibles.

## Ensayo guiado
double mitad=(double)7/2; // 3.5

## Encargo
Divide la reserva entera entre viajeros. El número de viajeros siempre es positivo.

Abre curso/60/N02/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N02
python3 taller.py ejecutar N02 -- 3 2
python3 taller.py pista N02 --nivel 1
python3 taller.py verificar N02
~~~

## Entradas y salidas
- ['3', '2'] → 1.5
- ['0', '3'] → 0.0
- ['8', '2'] → 4.0

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['3', '2']?

<details><summary>Explicación tras intentarlo</summary>

Convierte antes de dividir. Convertir después conserva un resultado ya truncado. Una división entre dos int descarta la parte fraccionaria antes de asignar el resultado. La conversión a double de un operando promueve al otro. Usa decimales si quieres repartir unidades divisibles.

[Solución de referencia](solucion/Main.java)
</details>
