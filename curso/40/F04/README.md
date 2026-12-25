# F04 · El carcaj
La forja de Kakariko · Inicial · 14 min · 10.36.49

El bucle for mejorado toma cada valor del arreglo una vez. Sigue el total después de cada vuelta.

## Ensayo guiado
int suma=3; suma+=7; // 10

## Encargo
Acumula los manojos de flechas en un bucle for.

Abre curso/40/F04/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F04
python3 taller.py ejecutar F04 -- 3 5 2
python3 taller.py pista F04 --nivel 1
python3 taller.py verificar F04
~~~

## Entradas y salidas
- ['3', '5', '2'] → 10
- [] → 0
- ['8', '1'] → 9

## Comprueba tu razonamiento
¿Cuántas flechas reuniste?

<details><summary>Explicación tras intentarlo</summary>

Cada paso añade el valor leído al total anterior. El contador pasa por 3, 8 y 10. El número de vueltas es 3.

[Solución de referencia](solucion/Main.java)
</details>
