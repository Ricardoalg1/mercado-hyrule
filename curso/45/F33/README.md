# F33 · Cerrar la compra
Archivo real · Intermedia · 18 min · 10.36.49

El servicio agrupa lectura y escritura. Spring aplica la transacción al entrar por el proxy desde otro componente.

## Ensayo guiado
var atributo = String.class.getAnnotation(Deprecated.class); // null si falta

## Encargo
Delimita una transacción Spring sobre comprar. Consulta por nombre si el método es transaccional.

Abre curso/45/F33/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F33
python3 taller.py ejecutar F33 -- comprar
python3 taller.py pista F33 --nivel 1
python3 taller.py verificar F33
~~~

## Entradas y salidas
- ['comprar'] → true
- ['leer'] → false
- ['consultar'] → false

## Comprueba tu razonamiento
Completa la anotación sin @.

<details><summary>Explicación tras intentarlo</summary>

Spring intercepta las llamadas externas al servicio para confirmar o revertir el cambio. Este inspector solo revisa la declaración. Una excepción de ejecución provoca rollback por defecto. Una autollamada interna puede evitar el proxy.

[Solución de referencia](solucion/Main.java)
</details>
