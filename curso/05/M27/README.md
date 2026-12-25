# M27 · La ficha persistente
Akkala · Intermedia · 17 min · 10.36.49

El dominio conserva Producto sin anotaciones de base de datos. FilaProducto adapta los campos a una tabla y un constructor sin argumentos permite que JPA reconstruya filas.

## Ensayo guiado
var atributo = String.class.getAnnotation(Deprecated.class); // null si falta

## Encargo
Distingue la entidad persistente Fila de su DTO.

Abre curso/05/M27/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M27
python3 taller.py ejecutar M27 -- Fila
python3 taller.py pista M27 --nivel 1
python3 taller.py verificar M27
~~~

## Entradas y salidas
- ['Fila'] → true
- ['DTO'] → false
- ['otra'] → false

## Comprueba tu razonamiento
Marca la fila que administrará JPA.

<details><summary>Explicación tras intentarlo</summary>

La identidad y la versión se guardan en la entidad, el DTO solo transporta datos. La entidad representa una fila del almacén. Producto sigue sin depender de anotaciones de persistencia.

[Solución de referencia](solucion/Main.java)
</details>
