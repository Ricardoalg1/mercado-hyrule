# M40 · Un sello por petición
Tarrey · Intermedia · 14 min · 10.36.49

Las solicitudes de Angular son inmutables. El interceptor copia solo las destinadas al catálogo local y adjunta el pase en memoria. La petición inicial de credenciales queda fuera de esa condición.

## Ensayo guiado
const nuevo = {...anterior, stock:5}; // copia con stock distinto

## Encargo
Crea una copia de la solicitud con Bearer y el pase ficticio solo para /productos.

Abre curso/07/M40/ejercicio/main.ts desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M40
python3 taller.py ejecutar M40 -- /productos abc
python3 taller.py pista M40 --nivel 1
python3 taller.py verificar M40
~~~

## Entradas y salidas
- ['/productos', 'abc'] → Bearer abc sin-pase
- ['/pases', 'abc'] → sin-pase sin-pase
- ['/otra', 'xy'] → sin-pase sin-pase

## Comprueba tu razonamiento
Crea una copia con la cabecera de autorización.

<details><summary>Explicación tras intentarlo</summary>

Mantén intacta la petición original y limita a qué destino agregas la cabecera. Las peticiones son inmutables. El interceptor adjunta el pase a una copia dirigida al catálogo.

[Solución de referencia](solucion/main.ts)
</details>
