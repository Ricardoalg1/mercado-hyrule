# J44 · Formularios y sesiones
Puertas de Gerudo · Avanzada · 15 min · 10.36.49

Con formLogin, una aplicación MVC puede mantener la identidad en sesión. Cuando el navegador envía cookies automáticamente, las operaciones de cambio necesitan protección CSRF.

## Ensayo guiado
String sesion = "ficha-A", formulario = "ficha-B"; // Valores didácticos distintos
boolean coincide = sesion.equals(formulario); // false, se rechaza el cambio

## Encargo
Modela el formulario. GET permite lectura. POST requiere un marcador CSRF distinto de - e igual al de la sesión. Recibes método, esperado, recibido. Imprime 200 o 403.

Abre curso/18/J44/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J44
python3 taller.py ejecutar J44 -- GET - -
python3 taller.py pista J44 --nivel 1
python3 taller.py verificar J44
~~~

## Entradas y salidas
- ['GET', '-', '-'] → 200
- ['POST', 'A', 'A'] → 200
- ['POST', 'A', 'B'] → 403
- ['POST', '-', '-'] → 403

## Comprueba tu razonamiento
¿Qué debe acompañar al POST del formulario con CSRF habilitado?

<details><summary>Explicación tras intentarlo</summary>

Compara solo marcadores ficticios. En un servidor real delega la validación al filtro CSRF del framework.

[Solución de referencia](solucion/Main.java)
</details>
