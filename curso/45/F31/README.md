# F31 · Una llave por encargo
Archivo real · Intermedia · 16 min · 10.36.49

Una clave primaria evita dos filas con la misma identidad. Usa el UUID enviado en la cabecera del pedido.

## Ensayo guiado
var atributo = String.class.getAnnotation(Deprecated.class); // null si falta

## Encargo
Señala el identificador de la entidad y comprueba un campo por nombre.

Abre curso/45/F31/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F31
python3 taller.py ejecutar F31 -- id
python3 taller.py pista F31 --nivel 1
python3 taller.py verificar F31
~~~

## Entradas y salidas
- ['id'] → true
- ['version'] → false
- ['item'] → false

## Comprueba tu razonamiento
Marca la clave primaria sin escribir @.

<details><summary>Explicación tras intentarlo</summary>

La versión cambia con actualizaciones y el identificador permanece estable. La versión inicialmente nula también permite a Spring Data reconocer una entidad nueva con ID asignado.

[Solución de referencia](solucion/Main.java)
</details>
