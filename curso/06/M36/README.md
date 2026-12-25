# M36 · El pase de un solo viajero
Desierto Gerudo · Intermedia · 15 min · 10.36.49

La respuesta de autenticación contiene un pase reutilizable durante su vigencia. La directiva no-store indica a las cachés que no deben conservar la respuesta.

## Ensayo guiado
CacheControl.noCache().getHeaderValue() // no-cache

## Encargo
Responde con no-store al emitir un pase y no-cache para el catálogo. Imprime el valor de la cabecera.

Abre curso/06/M36/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M36
python3 taller.py ejecutar M36 -- pase
python3 taller.py pista M36 --nivel 1
python3 taller.py verificar M36
~~~

## Entradas y salidas
- ['pase'] → no-store
- ['catalogo'] → no-cache
- ['articulo'] → no-cache

## Comprueba tu razonamiento
Evita almacenar la respuesta del emisor en la caché HTTP.

<details><summary>Explicación tras intentarlo</summary>

no-cache permite conservar la copia si se revalida. Un pase requiere impedir su almacenamiento. La respuesta pide a las cachés que no almacenen el pase. El cliente también debe descartarlo al salir.

[Solución de referencia](solucion/Main.java)
</details>
