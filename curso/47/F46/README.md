# F46 · Dos puestos de venta
Observatorio de Akkala · Intermedia · 14 min · 10.36.49

Varias réplicas pueden compartir trabajo. El ejemplo supone carga uniforme, sin fallos ni coste de coordinación.

## Ensayo guiado
Math.ceilDiv(7,2) // 4

## Encargo
Calcula cuántas solicitudes recibe la réplica más ocupada con reparto uniforme. Recibe demanda y réplicas positivas.

Abre curso/47/F46/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F46
python3 taller.py ejecutar F46 -- 120 3
python3 taller.py pista F46 --nivel 1
python3 taller.py verificar F46
~~~

## Entradas y salidas
- ['120', '3'] → 40
- ['11', '3'] → 4
- ['0', '2'] → 0

## Comprueba tu razonamiento
¿Cuántas peticiones recibe cada réplica por segundo?

<details><summary>Explicación tras intentarlo</summary>

Una división truncada pierde las solicitudes sobrantes. 120 dividido por 3 da 40. La sesión y la base en memoria del laboratorio aún no se comparten.

[Solución de referencia](solucion/Main.java)
</details>
