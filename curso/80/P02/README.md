# P02 · Consultas JDBC parametrizadas
Archivo de Akkala · Avanzada · 24 min · 10.36.49

PreparedStatement separa el texto de la consulta y sus parámetros. Los índices de JDBC comienzan en uno. Usa setString para nombres y setInt para números. Incluso si una entrada contiene comillas se interpreta como un dato.

## Ensayo guiado
SELECT * FROM venta WHERE precio > ?
Con setInt(1, 8) se conservan los precios mayores que ocho.

## Encargo
Consulta la suma de rupias de una aldea por nombre con PreparedStatement. Devuelve cero si no hay ventas.

Abre curso/80/P02/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar P02
python3 taller.py ejecutar P02 -- K
python3 taller.py pista P02 --nivel 1
python3 taller.py verificar P02
~~~

## Entradas y salidas
- ['K'] → 16
- ['T'] → 9
- ['Z'] → 0
- ["O'Neil"] → 2

## Comprueba tu razonamiento
¿Cómo enlazas el primer nombre?

<details><summary>Explicación tras intentarlo</summary>

SUM devuelve NULL sin filas. COALESCE proporciona el cero. Asigna el nombre al parámetro después de preparar el SQL.

[Solución de referencia](solucion/Main.java)
</details>
