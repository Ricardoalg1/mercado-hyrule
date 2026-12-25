# N29 · Clean Code y refactorización
Ciudadela · Avanzada · 14 min · 10.36.49

Extraer una función permite nombrar una regla de negocio. Un cambio de estructura conserva el comportamiento observable. Antes de refactorizar, define ejemplos del límite y de los dos lados.

## Ensayo guiado
static boolean agotado(int stock){return stock==0;} // separa la regla

## Encargo
Extrae el envío gratis a partir de 50 rupias en un método. Por debajo se cobran cinco rupias.

Abre curso/65/N29/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N29
python3 taller.py ejecutar N29 -- 49
python3 taller.py pista N29 --nivel 1
python3 taller.py verificar N29
~~~

## Entradas y salidas
- ['49'] → 5
- ['50'] → 0
- ['51'] → 0
- ['0'] → 5

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['49']?

<details><summary>Explicación tras intentarlo</summary>

Nombra el importe para que el límite resulte legible. Comprueba la igualdad exacta. Extraer una función permite nombrar una regla de negocio. Un cambio de estructura conserva el comportamiento observable. Antes de refactorizar, define ejemplos del límite y de los dos lados.

[Solución de referencia](solucion/Main.java)
</details>
