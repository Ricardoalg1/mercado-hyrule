# M31 · Viajar sin sesión
Desierto Gerudo · Intermedia · 16 min · 10.36.49

Solo /pases y el catálogo usan esta cadena. Cada petición al catálogo debe traer un token explícito. La API de pedidos anterior conserva su propia sesión y sus controles CSRF.

## Ensayo guiado
SessionCreationPolicy.ALWAYS // permite crear sesión siempre

## Encargo
Aplica la política sin estado únicamente al perfil api. Muestra la política del perfil.

Abre curso/06/M31/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M31
python3 taller.py ejecutar M31 -- api
python3 taller.py pista M31 --nivel 1
python3 taller.py verificar M31
~~~

## Entradas y salidas
- ['api'] → STATELESS
- ['web'] → IF_REQUIRED
- ['sesion'] → IF_REQUIRED

## Comprueba tu razonamiento
Indica que esta cadena no debe obtener la identidad de una sesión HTTP.

<details><summary>Explicación tras intentarlo</summary>

Así cada solicitud de API debe presentar su credencial. Cada petición al bazar presenta su pase. El servidor no recuerda una autenticación anterior en una sesión HTTP.

[Solución de referencia](solucion/Main.java)
</details>
