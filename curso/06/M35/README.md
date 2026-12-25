# M35 · El reloj de arena
Desierto Gerudo · Intermedia · 14 min · 10.36.49

El paseo dura diez minutos. Instant representa un momento y es inmutable. El cálculo genera otro instante para el campo exp sin modificar el valor inicial.

## Ensayo guiado
Instant.EPOCH.plusSeconds(60) // un minuto después

## Encargo
Calcula la caducidad de un pase diez minutos después de su emisión, en segundos Unix.

Abre curso/06/M35/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M35
python3 taller.py ejecutar M35 -- 0
python3 taller.py pista M35 --nivel 1
python3 taller.py verificar M35
~~~

## Entradas y salidas
- ['0'] → 600
- ['30'] → 630
- ['2000'] → 2600

## Comprueba tu razonamiento
Añade 600 segundos al instante de emisión.

<details><summary>Explicación tras intentarlo</summary>

Instant es inmutable. Usa el valor que devuelve la operación. Se suman 600 segundos al instante de emisión, así que la ventana nominal es de diez minutos.

[Solución de referencia](solucion/Main.java)
</details>
