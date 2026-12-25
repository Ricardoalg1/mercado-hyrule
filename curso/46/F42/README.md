# F42 · La lista de invitados
Guardia de la ciudadela · Intermedia · 13 min · 10.36.49

Filtra por identidad en la consulta antes de aplicar la paginación. De lo contrario puedes revelar conteos o páginas incompletas.

## Ensayo guiado
Stream.of(4,1,4).skip(1).count() // 2

## Encargo
Recibe el usuario y luego los compradores de cada pedido. Cuenta solo los suyos.

Abre curso/46/F42/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F42
python3 taller.py ejecutar F42 -- Link Link Zelda Link
python3 taller.py pista F42 --nivel 1
python3 taller.py verificar F42
~~~

## Entradas y salidas
- ['Link', 'Link', 'Zelda', 'Link'] → 2
- ['Zelda', 'Link'] → 0
- ['Link'] → 0

## Comprueba tu razonamiento
¿Qué debe devolver la lista de un viajero nuevo?

<details><summary>Explicación tras intentarlo</summary>

Separa el parámetro de búsqueda de los datos contados. Limitar la consulta por usuario cubre también el listado. La comprobación de detalle sigue siendo necesaria.

[Solución de referencia](solucion/Main.java)
</details>
