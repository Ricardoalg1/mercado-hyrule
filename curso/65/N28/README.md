# N28 · TDD con Mockito y JUnit
Ciudadela · Avanzada · 19 min · 10.36.49

En TDD se empieza con una prueba que falla, se implementa el caso mínimo y se refactoriza con la prueba en verde. Mockito permite simular un colaborador y JUnit compara valores. Evita simular la propia operación que quieres probar.

## Ensayo guiado
when(lector.nombre()).thenReturn("Impa"); // lectura controlada

## Encargo
Programa el catálogo simulado para devolver el precio recibido y conserva la aserción que valida dos unidades.

Abre curso/65/N28/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N28
python3 taller.py ejecutar N28 -- 3
python3 taller.py pista N28 --nivel 1
python3 taller.py verificar N28
~~~

## Entradas y salidas
- ['3'] → 6
- ['20'] → 40
- ['0'] → 0

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['3']?

<details><summary>Explicación tras intentarlo</summary>

Un mock de int sin configurar devuelve cero. Configura el comportamiento antes de llamar al servicio. En TDD se empieza con una prueba que falla, se implementa el caso mínimo y se refactoriza con la prueba en verde. Mockito permite simular un colaborador y JUnit compara valores. Evita simular la propia operación que quieres probar.

[Solución de referencia](solucion/Main.java)
</details>
