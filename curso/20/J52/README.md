# J52 · Demanda y cancelación
Observatorio de Purah · Avanzada · 21 min · 10.36.49

StepVerifier permite declarar demanda inicial y comprobar señales en orden. Con demanda cero el suscriptor aún no ha pedido valores.

## Ensayo guiado
var flujo = Flux.just("lago","río"); // Dos señales posibles
reactor.test.StepVerifier.create(flujo,1).expectNext("lago").thenCancel().verify(); // Solicita una, comprueba su valor y cancela

## Encargo
Solicita x valores (1 a 10) de un Flux de diez con demanda inicial cero en StepVerifier. Cancela después y muestra la cantidad recibida.

Abre curso/20/J52/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J52
python3 taller.py ejecutar J52 -- 1
python3 taller.py pista J52 --nivel 1
python3 taller.py verificar J52
~~~

## Entradas y salidas
- ['1'] → 1
- ['10'] → 10
- ['4'] → 4
- ['2'] → 2

## Comprueba tu razonamiento
¿Cómo autorizas el siguiente elemento de la prueba?

<details><summary>Explicación tras intentarlo</summary>

El verificador controla la demanda del suscriptor. El contador observa cuántas señales llegaron realmente.

[Solución de referencia](solucion/Main.java)
</details>
