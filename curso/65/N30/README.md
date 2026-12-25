# N30 · Documentación del contrato
Ciudadela · Avanzada · 17 min · 10.36.49

Javadoc permite documentar parámetros, resultados y excepciones en el propio código. Explica las unidades y los límites para que quien llama al método no tenga que leer su implementación.

## Ensayo guiado
/** @return número de puestos abiertos */
int abiertos(){ return 3; }

## Encargo
Documenta con @param y @return el conversor de minutos a segundos y completa el cálculo. El dato de entrada es no negativo.

Abre curso/65/N30/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N30
python3 taller.py ejecutar N30 -- 0
python3 taller.py pista N30 --nivel 1
python3 taller.py verificar N30
~~~

## Entradas y salidas
- ['0'] → 0
- ['1'] → 60
- ['10'] → 600

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['0']?

<details><summary>Explicación tras intentarlo</summary>

El nombre indica la salida. El parámetro debe identificar la unidad inicial. Javadoc permite documentar parámetros, resultados y excepciones en el propio código. Explica las unidades y los límites para que quien llama al método no tenga que leer su implementación.

[Solución de referencia](solucion/Main.java)
</details>
