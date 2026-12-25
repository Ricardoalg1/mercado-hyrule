# F25 · El taller de objetos
Mostrador de Hatelia · Intermedia · 18 min · 10.36.49

Spring puede construir clases de dominio sin anotarlas. Una fábrica registra Pricing y recibe Catalog como parámetro.

## Ensayo guiado
var atributo = String.class.getAnnotation(Deprecated.class); // null si falta

## Encargo
Publica el método precio como fábrica de beans y consulta la anotación por nombre.

Abre curso/44/F25/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F25
python3 taller.py ejecutar F25 -- base
python3 taller.py pista F25 --nivel 1
python3 taller.py verificar F25
~~~

## Entradas y salidas
- ['base'] → false
- ['tasa'] → false
- ['precio'] → true

## Comprueba tu razonamiento
¿Qué anotación registra el resultado? Omite @.

<details><summary>Explicación tras intentarlo</summary>

El contenedor administra el objeto devuelto por la fábrica. El contenedor resuelve el parámetro por tipo. Dos candidatos sin distinguir pueden volver ambigua la elección.

[Solución de referencia](solucion/Main.java)
</details>
