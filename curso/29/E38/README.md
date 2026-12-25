# E38 · Enlaces de los santuarios
Consejo de Hyrule · Avanzada · 15 min · 10.36.49

Un enlace corto resuelve un alias a un destino permitido. Una restricción única detecta colisiones. La caducidad debe respetarse también en caché.

## Ensayo guiado
int ahora = 90, vence = 100; // El alias caduca en diez segundos
int ttl = Math.min(60,vence-ahora); // La caché conserva el destino solo diez segundos

## Encargo
Evalúa un alias de wiki existente con caducidad x y reloj y. Si ya caducó responde 410. Permite solo destinos que comiencen por /wiki/ y devuelve 302 o 400.

Abre curso/29/E38/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E38
python3 taller.py ejecutar E38 -- 10 9 /wiki/A
python3 taller.py pista E38 --nivel 1
python3 taller.py verificar E38
~~~

## Entradas y salidas
- ['10', '9', '/wiki/A'] → 302
- ['10', '10', '/wiki/B'] → 410
- ['9', '2', '/otro'] → 400
- ['5', '0', '//otro'] → 400

## Comprueba tu razonamiento
Si la ruta del santuario puede cambiar mañana, ¿qué redirección evita prometer permanencia?

<details><summary>Explicación tras intentarlo</summary>

Revisa la vigencia antes de servir una ruta interna canónica. La redirección temporal permite cambiarla mañana.

[Solución de referencia](solucion/Main.java)
</details>
