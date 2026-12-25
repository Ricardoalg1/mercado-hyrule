# J53 · Puntos de control
Observatorio de Purah · Avanzada · 19 min · 10.36.49

Una excepción asíncrona puede perder el contexto de ensamblado. Un checkpoint descriptivo ayuda a identificar la parte de la cadena implicada.

## Ensayo guiado
var fallo = Mono.error(new IllegalStateException("sin mapa")); // Crea una señal de error
fallo.checkpoint("tablon").subscribe(v -> {},e -> e.printStackTrace()); // El rastro incluye la etapa tablon

## Encargo
Añade al flujo un checkpoint cuyo nombre venga en a[0]. Provoca el error y muestra si alguna excepción suprimida contiene la etiqueta.

Abre curso/20/J53/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J53
python3 taller.py ejecutar J53 -- feria-kakariko
python3 taller.py pista J53 --nivel 1
python3 taller.py verificar J53
~~~

## Entradas y salidas
- ['feria-kakariko'] → true
- ['g-2'] → true
- ['torre-5'] → true

## Comprueba tu razonamiento
¿Qué etiqueta del laboratorio identifica el cálculo de turnos?

<details><summary>Explicación tras intentarlo</summary>

Reactor incorpora la etiqueta al diagnóstico en la excepción suprimida. Inserta el punto después de la operación que puede fallar.

[Solución de referencia](solucion/Main.java)
</details>
