# P04 · Errores uniformes de la tienda
Ciudadela · Avanzada · 17 min · 10.36.49

Un manejador global con @RestControllerAdvice puede centralizar excepciones de varios controladores. ProblemDetail estandariza el estado HTTP y los detalles públicos. Excluye trazas y valores privados del mensaje.

## Ensayo guiado
var problema = ProblemDetail.forStatus(403);
El estado refleja que el usuario no tiene permiso.

## Encargo
Construye ProblemDetail con código x y detalle a[1]. Muestra estado/detalle.

Abre curso/81/P04/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar P04
python3 taller.py ejecutar P04 -- 404 ausente
python3 taller.py pista P04 --nivel 1
python3 taller.py verificar P04
~~~

## Entradas y salidas
- ['404', 'ausente'] → 404/ausente
- ['409', 'duplicado'] → 409/duplicado
- ['400', 'cantidad'] → 400/cantidad
- ['422', 'invalido'] → 422/invalido

## Comprueba tu razonamiento
¿Qué dato puede presentarse al cliente?

<details><summary>Explicación tras intentarlo</summary>

El código se transforma a HttpStatusCode y el detalle se deriva del mensaje de dominio. Usa ambos accesores.

[Solución de referencia](solucion/Main.java)
</details>
