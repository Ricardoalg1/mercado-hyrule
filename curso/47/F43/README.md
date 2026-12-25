# F43 · El mapa del mercado
Observatorio de Akkala · Intermedia · 14 min · 10.36.49

Separa objetivos funcionales de objetivos medibles. Plantea un presupuesto de tiempo de respuesta para las consultas.

## Ensayo guiado
Math.ceil(3*0.5) // rango 2

## Encargo
Calcula el p95 por rango más cercano de una serie no vacía de latencias y decide si cumple 200 ms.

Abre curso/47/F43/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F43
python3 taller.py ejecutar F43 -- 200
python3 taller.py pista F43 --nivel 1
python3 taller.py verificar F43
~~~

## Entradas y salidas
- ['200'] → true
- ['210', '5'] → false
- ['1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '201'] → true

## Comprueba tu razonamiento
¿Qué representa p95?

<details><summary>Explicación tras intentarlo</summary>

Redondea el rango hacia arriba y resta uno para indexar desde cero. Ordena las mediciones. Al menos el 95 % debe quedar dentro del objetivo. Son cifras de práctica.

[Solución de referencia](solucion/Main.java)
</details>
