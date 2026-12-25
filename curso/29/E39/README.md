# E39 · Noticias de las aldeas
Consejo de Hyrule · Avanzada · 15 min · 10.36.49

En un feed se puede distribuir al publicar o reunir al leer. Una cuenta con millones de seguidores puede hacer muy costosa cada escritura.

## Ensayo guiado
SELECT id,fecha FROM avisos ORDER BY fecha DESC,id DESC LIMIT 5 // El ID desempata avisos de la misma fecha para que el cursor sea estable

## Encargo
Obtén las tres noticias con mayor ID numérico de la mezcla de aldeas, sin repetirlas y en orden descendente.

Abre curso/29/E39/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E39
python3 taller.py ejecutar E39 -- 2 2 10 1 8
python3 taller.py pista E39 --nivel 1
python3 taller.py verificar E39
~~~

## Entradas y salidas
- ['2', '2', '10', '1', '8'] → [10, 8, 2]
- ['1', '1'] → [1]
- [] → []
- ['12', '9'] → [12, 9]

## Comprueba tu razonamiento
¿Qué alternativa evita generar millones de copias para cada anuncio real?

<details><summary>Explicación tras intentarlo</summary>

Convierte los IDs a números antes de ordenar. Elimina duplicados antes de recortar la página.

[Solución de referencia](solucion/Main.java)
</details>
