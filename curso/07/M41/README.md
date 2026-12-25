# M41 · La estantería despierta
Tarrey · Intermedia · 14 min · 10.36.49

HttpClient devuelve un Observable. La suscripción inicia la solicitud y entrega la lista cuando llega la respuesta. La señal productos actualiza la vista sin recargar la página.

## Ensayo guiado
fuente.subscribe({next:console.log,error:console.error}); // dos vías

## Encargo
Suscríbete al emisor de prueba. Guarda la cantidad recibida o -1 si hay error.

Abre curso/07/M41/ejercicio/main.ts desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M41
python3 taller.py ejecutar M41 -- a b
python3 taller.py pista M41 --nivel 1
python3 taller.py verificar M41
~~~

## Entradas y salidas
- ['a', 'b'] → 2
- ['error'] → -1
- [] → 0

## Comprueba tu razonamiento
Conecta el flujo de productos con la vista.

<details><summary>Explicación tras intentarlo</summary>

El emisor llama a next con la lista o a error cuando falla. La suscripción inicia la consulta y entrega la lista al estado de la pantalla cuando llega la respuesta.

[Solución de referencia](solucion/main.ts)
</details>
