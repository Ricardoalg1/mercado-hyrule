# F47 · El catálogo veloz
Observatorio de Akkala · Intermedia · 14 min · 10.36.49

Una caché de lectura ahorra consultas. Si cambia un precio, invalida o limita la antigüedad y recalcula al confirmar.

## Ensayo guiado
7*30/100 // 2 aciertos

## Encargo
Calcula lecturas al origen con demanda y porcentaje entero de aciertos. Trunca los aciertos.

Abre curso/47/F47/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F47
python3 taller.py ejecutar F47 -- 100 80
python3 taller.py pista F47 --nivel 1
python3 taller.py verificar F47
~~~

## Entradas y salidas
- ['100', '80'] → 20
- ['3', '50'] → 2
- ['40', '100'] → 0

## Comprueba tu razonamiento
¿Cuántas llegan al almacenamiento por segundo?

<details><summary>Explicación tras intentarlo</summary>

Resta a la demanda el número de aciertos completos. El 20 % restante falla en caché. Una caché de cotizaciones no es la autoridad de la compra.

[Solución de referencia](solucion/Main.java)
</details>
