# M13 · La ficha desaparecida
Hatelia · Intermedia · 14 min · 10.36.49

Buscar una reliquia puede no producir resultado. Expresar esa ausencia en el tipo obliga a quien consume la interfaz a decidir qué hacer. obtenerTodos devuelve una lista, incluso vacía.

## Ensayo guiado
Optional.ofNullable(null).orElse("vacío") // vacío

## Encargo
Busca en el catálogo 1=leche y 2=manzana. Devuelve ausente si falta la ficha.

Abre curso/03/M13/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M13
python3 taller.py ejecutar M13 -- 1
python3 taller.py pista M13 --nivel 1
python3 taller.py verificar M13
~~~

## Entradas y salidas
- ['1'] → leche
- ['2'] → manzana
- ['8'] → ausente

## Comprueba tu razonamiento
Completa el retorno que distingue una ficha ausente de una presente.

<details><summary>Explicación tras intentarlo</summary>

Map.get puede devolver null. Crea un contenedor que admita esa ausencia. Una búsqueda sin coincidencia devuelve un contenedor vacío. El puesto puede decidir cómo responder al viajero.

[Solución de referencia](solucion/Main.java)
</details>
