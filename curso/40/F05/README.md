# F05 · Fuente de las hadas
La forja de Kakariko · Inicial · 16 min · 10.36.49

Un método puede calcular un valor y devolverlo con return. Math.min elige el menor de dos números para evitar superar el límite.

## Ensayo guiado
Math.min(5,9) // 5

## Encargo
Cura al viajero sin superar diez corazones.

Abre curso/40/F05/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F05
python3 taller.py ejecutar F05 -- 8 5
python3 taller.py pista F05 --nivel 1
python3 taller.py verificar F05
~~~

## Entradas y salidas
- ['8', '5'] → 10
- ['3', '1'] → 4
- ['0', '0'] → 0

## Comprueba tu razonamiento
¿Qué devuelve heal(8, 5)?

<details><summary>Explicación tras intentarlo</summary>

Elige el menor entre la suma y la capacidad. La suma da 13, pero el máximo de vida es 10. La llamada devuelve el menor de ambos.

[Solución de referencia](solucion/Main.java)
</details>
