# J45 · OpenID Connect
Puertas de Gerudo · Avanzada · 15 min · 10.36.49

OIDC añade identidad a OAuth 2.0. El cliente valida el ID token destinado a él. Una API recibe un access token emitido para su recurso.

## Ensayo guiado
String destino = "inventario"; // Audiencia en una credencial ya verificada
boolean sirve = destino.equals("avisos"); // false, el servicio de avisos la rechaza

## Encargo
Clasifica metadatos ya validados. ID con destino cliente sirve para sesión. ACCESS con destino api sirve para consulta. En los demás casos responde rechazo.

Abre curso/18/J45/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J45
python3 taller.py ejecutar J45 -- ID cliente
python3 taller.py pista J45 --nivel 1
python3 taller.py verificar J45
~~~

## Entradas y salidas
- ['ID', 'cliente'] → sesión
- ['ID', 'api'] → rechazo
- ['ACCESS', 'api'] → consulta
- ['ACCESS', 'cliente'] → rechazo

## Comprueba tu razonamiento
¿Qué usa el cliente para reconocer la sesión OIDC del viajero?

<details><summary>Explicación tras intentarlo</summary>

El destinatario y el tipo deben coincidir. Esta clasificación presupone que el proveedor ya verificó los tokens.

[Solución de referencia](solucion/Main.java)
</details>
