# J18 · Retirada y errores
Mercado de la Ciudadela · Intermedia · 18 min · 10.36.49

DELETE puede responder 204 la primera vez y 404 la segunda. El estado solicitado sigue siendo la ausencia de la ficha.

## Ensayo guiado
var fichas = new HashSet<>(Set.of(5)); // Existe solo una llave
boolean primera = fichas.remove(5); // true, queda vacío
boolean segunda = fichas.remove(5); // false, sigue vacío

## Encargo
Retira en orden los identificadores indicados del catálogo 73,74. Imprime los códigos HTTP de cada DELETE separados por comas.

Abre curso/11/J18/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J18
python3 taller.py ejecutar J18 -- 73 73
python3 taller.py pista J18 --nivel 1
python3 taller.py verificar J18
~~~

## Entradas y salidas
- ['73', '73'] → 204,404
- ['74', '73'] → 204,204
- ['10'] → 404
- ['74', '74', '73'] → 204,404,204

## Comprueba tu razonamiento
¿Qué distingue un recurso ausente de una petición mal formada?

<details><summary>Explicación tras intentarlo</summary>

remove informa si existía la clave. Repetir el borrado deja el mismo estado aunque cambie la respuesta.

[Solución de referencia](solucion/Main.java)
</details>
