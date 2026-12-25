# E24 · Redundancia
Torres de vigilancia · Avanzada · 15 min · 10.36.49

Con N+1 se deja margen para perder una instancia. Dos procesos sobre el mismo equipo comparten varios modos de fallo.

## Ensayo guiado
int demanda = 161, capacidad = 80; // Datos de la jornada
int minimo = (demanda + capacidad - 1)/capacidad; // Redondea hacia arriba a 3
int conReserva = minimo + 1; // Cuatro soportan una pérdida

## Encargo
Calcula puestos mínimos de capacidad y para demanda x, más una réplica de reserva.

Abre curso/25/E24/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E24
python3 taller.py ejecutar E24 -- 240 80
python3 taller.py pista E24 --nivel 1
python3 taller.py verificar E24
~~~

## Entradas y salidas
- ['240', '80'] → 4
- ['241', '80'] → 5
- ['0', '80'] → 1
- ['1', '80'] → 2

## Comprueba tu razonamiento
Si hacen falta tres puestos para la demanda, ¿cuántos permiten perder uno?

<details><summary>Explicación tras intentarlo</summary>

Redondea hacia arriba antes de añadir la reserva. La pérdida de una instancia todavía debe permitir atender toda la demanda.

[Solución de referencia](solucion/Main.java)
</details>
