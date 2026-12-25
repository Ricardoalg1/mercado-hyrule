# F50 · Esperar la confirmación
Atalaya del mercado · Intermedia · 18 min · 10.36.49

Un contador de pedidos confirmados debe ignorar las operaciones que revierten la transacción.

## Ensayo guiado
var atributo = String.class.getAnnotation(Deprecated.class); // null si falta

## Encargo
Vincula el observador de ventas a la fase posterior a la confirmación. Compara la fase introducida.

Abre curso/48/F50/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F50
python3 taller.py ejecutar F50 -- AFTER_COMMIT
python3 taller.py pista F50 --nivel 1
python3 taller.py verificar F50
~~~

## Entradas y salidas
- ['AFTER_COMMIT'] → true
- ['BEFORE_COMMIT'] → false
- ['AFTER_ROLLBACK'] → false

## Comprueba tu razonamiento
¿En qué fase se ejecuta por defecto?

<details><summary>Explicación tras intentarlo</summary>

El registro exitoso depende de que la transacción haya confirmado. El oyente espera el commit. Sin transacción se omite de forma predeterminada.

[Solución de referencia](solucion/Main.java)
</details>
