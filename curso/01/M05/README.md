# M05 · Dos sellos iguales
Kakariko · Inicial · 13 min · 10.36.49

Los objetos Long con el mismo número pueden ser instancias distintas. La comparación de referencias puede parecer correcta con algunos valores pequeños. La ficha garantiza un ID no nulo.

## Ensayo guiado
Long.valueOf(900).equals(900L) // true

## Encargo
Compara dos ID Long por su valor numérico.

Abre curso/01/M05/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M05
python3 taller.py ejecutar M05 -- 700 700
python3 taller.py pista M05 --nivel 1
python3 taller.py verificar M05
~~~

## Entradas y salidas
- ['700', '700'] → true
- ['700', '701'] → false
- ['01', '1'] → true

## Comprueba tu razonamiento
Compara por valor el ID leído y el registrado.

<details><summary>Explicación tras intentarlo</summary>

Dos objetos con el mismo número pueden ocupar posiciones de memoria distintas. El ID primitivo se convierte en Long para comparar su valor con el del registro. Comparar referencias podría distinguir dos cajas del mismo número.

[Solución de referencia](solucion/Main.java)
</details>
