# M33 · La entrada de la viajera
Desierto Gerudo · Intermedia · 23 min · 10.36.49

Antes de emitir el pase, delega la comprobación de credenciales al gestor de Spring. La contraseña no forma parte de los datos del token ni de la respuesta.

## Ensayo guiado
var autorizado = resultado.isAuthenticated(); // lee el estado

## Encargo
Invoca el administrador simulado de Spring con el nombre recibido. Muestra 401 si rechaza al viajero y 200 si lo admite.

Abre curso/06/M33/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M33
python3 taller.py ejecutar M33 -- Link
python3 taller.py pista M33 --nivel 1
python3 taller.py verificar M33
~~~

## Entradas y salidas
- ['Link'] → 200
- ['link'] → 401
- ['Otro'] → 401

## Comprueba tu razonamiento
Invoca la verificación del usuario traveler.

<details><summary>Explicación tras intentarlo</summary>

El administrador de prueba decide el resultado. En producción se validan credenciales reales. El gestor comprueba las credenciales antes de emitir el pase. Una clave incorrecta debe detener el proceso.

[Solución de referencia](solucion/Main.java)
</details>
