# M29 · El libro de cambios
Akkala · Intermedia · 19 min · 10.36.49

JPA sigue los cambios de una entidad gestionada durante la transacción. Al confirmar se sincronizan los campos. Una versión ayuda a detectar escrituras concurrentes.

## Ensayo guiado
var atributo = String.class.getAnnotation(Deprecated.class); // null si falta

## Encargo
Delimita una transacción Spring sobre reemplazar. Consulta por nombre si el método es transaccional.

Abre curso/05/M29/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M29
python3 taller.py ejecutar M29 -- reemplazar
python3 taller.py pista M29 --nivel 1
python3 taller.py verificar M29
~~~

## Entradas y salidas
- ['reemplazar'] → true
- ['leer'] → false
- ['consultar'] → false

## Comprueba tu razonamiento
Mantén la entidad gestionada durante la lectura y la copia de los cambios.

<details><summary>Explicación tras intentarlo</summary>

Spring intercepta las llamadas externas al servicio para confirmar o revertir el cambio. Este inspector solo revisa la declaración. La transacción delimita la lectura y la modificación de la ficha. Por sí sola no evita todas las escrituras concurrentes.

[Solución de referencia](solucion/Main.java)
</details>
