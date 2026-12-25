# F32 · Páginas de encargos
Archivo real · Intermedia · 15 min · 10.36.49

Slice permite saber si hay otra página sin exigir el total. Ordenar por una clave única hace predecible la consulta.

## Ensayo guiado
PageRequest.of(1,5).getOffset() // 5

## Encargo
Construye PageRequest con número de página y tamaño. Imprime el desplazamiento inicial.

Abre curso/45/F32/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F32
python3 taller.py ejecutar F32 -- 2 10
python3 taller.py pista F32 --nivel 1
python3 taller.py verificar F32
~~~

## Entradas y salidas
- ['2', '10'] → 20
- ['0', '4'] → 0
- ['3', '2'] → 6

## Comprueba tu razonamiento
¿Cuál es el desplazamiento si la primera página es 0?

<details><summary>Explicación tras intentarlo</summary>

La primera página se numera desde cero. Dos páginas completas contienen 20 filas. Con muchos cambios conviene evaluar cursores.

[Solución de referencia](solucion/Main.java)
</details>
