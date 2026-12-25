# M19 · El tablón de encargos
Ciudadela · Intermedia · 17 min · 10.36.49

El starter web reúne MVC y conversión JSON. Spring descubre el controlador desde el paquete de la aplicación. Sus respuestas se escriben en el cuerpo HTTP con ayuda de los convertidores.

## Ensayo guiado
var atributo = String.class.getAnnotation(Deprecated.class); // null si falta

## Encargo
Declara Puesto como controlador REST. Identifica cuál de las clases publica datos.

Abre curso/04/M19/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M19
python3 taller.py ejecutar M19 -- puesto
python3 taller.py pista M19 --nivel 1
python3 taller.py verificar M19
~~~

## Entradas y salidas
- ['puesto'] → true
- ['entidad'] → false
- ['otra'] → false

## Comprueba tu razonamiento
Marca la clase para devolver los artículos como JSON. Omite @.

<details><summary>Explicación tras intentarlo</summary>

El inspector busca la anotación en el tipo que recibe las peticiones. Spring envía la lista como cuerpo de la respuesta. El cliente puede leer los datos sin una plantilla HTML.

[Solución de referencia](solucion/Main.java)
</details>
