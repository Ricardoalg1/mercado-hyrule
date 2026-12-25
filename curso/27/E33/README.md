# E33 · Autorización por objeto
Guardia de la Ciudadela · Avanzada · 13 min · 10.36.49

Un viajero identificado puede ver sus propios recibos. Un permiso general para entrar en la tienda no demuestra propiedad de cada pedido.

## Ensayo guiado
SELECT total FROM recibos WHERE id = ? AND propietario = ? // El primer valor viene de la petición. El segundo procede de la sesión verificada

## Encargo
Recibes usuario autenticado y propietario del recibo. Devuelve 200 si coinciden exactamente o 404 para ocultar el recurso.

Abre curso/27/E33/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E33
python3 taller.py ejecutar E33 -- Link Zelda
python3 taller.py pista E33 --nivel 1
python3 taller.py verificar E33
~~~

## Entradas y salidas
- ['Link', 'Zelda'] → 404
- ['Link', 'Link'] → 200
- ['link', 'Link'] → 404
- ['Impa', 'Impa'] → 200

## Comprueba tu razonamiento
¿Qué condición debe incluir la lectura privada?

<details><summary>Explicación tras intentarlo</summary>

La identidad autenticada determina qué filas puede consultar el viajero. Un ID por sí solo no concede acceso.

[Solución de referencia](solucion/Main.java)
</details>
