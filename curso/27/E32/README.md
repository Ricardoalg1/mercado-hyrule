# E32 · Autenticación entre servicios
Guardia de la Ciudadela · Avanzada · 15 min · 10.36.49

El mercado debe validar el origen, la vigencia y el destinatario de una credencial antes de confiar en ella.

## Ensayo guiado
var destinos = Set.of("rutas","mapas"); // Destinos declarados en una credencial validada
boolean acepta = destinos.contains("cuentas"); // false, el destinatario es otro

## Encargo
Evalúa metadatos ya autenticados de un pase. Exige audiencia mercado, tiempo actual y y expiración z posterior. Devuelve 200 o 401.

Abre curso/27/E32/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E32
python3 taller.py ejecutar E32 -- otro 1 10
python3 taller.py pista E32 --nivel 1
python3 taller.py verificar E32
~~~

## Entradas y salidas
- ['otro', '1', '10'] → 401
- ['mercado', '9', '10'] → 200
- ['mercado', '10', '10'] → 401
- ['mercado', '11', '10'] → 401

## Comprueba tu razonamiento
El emisor es conocido pero el pase se emitió para otro servicio. ¿Qué hace el bazar?

<details><summary>Explicación tras intentarlo</summary>

Una audiencia incorrecta invalida el uso del pase en este servicio. La expiración excluye el instante límite.

[Solución de referencia](solucion/Main.java)
</details>
