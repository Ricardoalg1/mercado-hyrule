# J22 · Consultas acotadas
Archivo de Akkala · Intermedia · 14 min · 10.36.49

Una lista que carga una relación por cada producto puede generar N+1 consultas. Una proyección selecciona solo columnas necesarias.

## Ensayo guiado
SELECT posada.nombre, zona.nombre FROM posada JOIN zona ON posada.zona_id = zona.id // Una consulta resuelve también la zona de cada posada

## Encargo
Calcula cuántas consultas ahorras al reemplazar una consulta inicial y una por ficha por una única proyección. Recibes el tamaño del lote.

Abre curso/12/J22/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J22
python3 taller.py ejecutar J22 -- 20
python3 taller.py pista J22 --nivel 1
python3 taller.py verificar J22
~~~

## Entradas y salidas
- ['20'] → 20
- ['0'] → 0
- ['1'] → 1
- ['90'] → 90

## Comprueba tu razonamiento
¿Cómo detectas N+1 en la lista de puestos?

<details><summary>Explicación tras intentarlo</summary>

Al crecer la lista, crecen las lecturas individuales. La proyección trae cada aldea junto a su artículo en el mismo viaje.

[Solución de referencia](solucion/Main.java)
</details>
