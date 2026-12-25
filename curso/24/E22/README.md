# E22 · Publicación de eventos
Mensajeros de Hyrule · Avanzada · 16 min · 10.36.49

Ventas, estadísticas y avisos necesitan observar la misma compra de forma independiente. Cada suscripción tiene su propio avance.

## Ensayo guiado
int avisos = 12, cuentas = 9; // Dos lectores de la misma secuencia
avisos++; // Avisos procesa el evento 13
int diferencia = avisos - cuentas; // Cuentas va cuatro eventos por detrás

## Encargo
Para x eventos publicados y offsets y,z que indican cuántos leyó cada consumidor, imprime los dos retrasos separados por /.

Abre curso/24/E22/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E22
python3 taller.py ejecutar E22 -- 10 8 5
python3 taller.py pista E22 --nivel 1
python3 taller.py verificar E22
~~~

## Entradas y salidas
- ['10', '8', '5'] → 2/5
- ['0', '0', '0'] → 0/0
- ['9', '9', '3'] → 0/6
- ['8', '1', '8'] → 7/0

## Comprueba tu razonamiento
¿Qué permite entregar el mismo evento a los dos consumidores lógicos?

<details><summary>Explicación tras intentarlo</summary>

Cada suscripción conserva su posición. Los avisos pueden avanzar aunque las estadísticas se retrasen.

[Solución de referencia](solucion/Main.java)
</details>
