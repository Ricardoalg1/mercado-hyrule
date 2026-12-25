# M24 · Retirar la ficha de prueba
Ciudadela · Intermedia · 15 min · 10.36.49

Una baja puede terminar correctamente sin devolver una representación. El contrato usa 204 cuando elimina y 404 cuando no encuentra. El estado final en ambos casos es ausencia.

## Ensayo guiado
ResponseEntity.ok().build().getStatusCode().value() // 200

## Encargo
Si se borró la ficha devuelve una respuesta sin contenido. Si no existía, devuelve 404. Imprime el estado.

Abre curso/04/M24/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M24
python3 taller.py ejecutar M24 -- true
python3 taller.py pista M24 --nivel 1
python3 taller.py verificar M24
~~~

## Entradas y salidas
- ['true'] → 204
- ['false'] → 404
- ['TRUE'] → 204

## Comprueba tu razonamiento
Responde con éxito sin cuerpo tras retirar el escudo de prueba.

<details><summary>Explicación tras intentarlo</summary>

El constructor de respuesta fija el estado antes de llamar a build. El estado 204 confirma la retirada sin enviar un cuerpo. Otra consulta a esa dirección debe devolver 404.

[Solución de referencia](solucion/Main.java)
</details>
