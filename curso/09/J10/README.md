# J10 · Arranque de la feria
Forja de Goron · Intermedia · 14 min · 10.36.49

SpringApplication crea el contexto y prepara los componentes. El escaneo comienza normalmente en el paquete de la clase anotada con SpringBootApplication.

## Ensayo guiado
String raiz = "taller"; // El punto separa niveles
boolean hijo = "taller.mapa".startsWith(raiz+"."); // true, se incluye
boolean vecino = "talleres".startsWith(raiz+"."); // false, es otro nombre

## Encargo
Determina si el paquete del segundo argumento coincide con el paquete raíz o es un subpaquete suyo.

Abre curso/09/J10/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J10
python3 taller.py ejecutar J10 -- dev.app dev.app.api
python3 taller.py pista J10 --nivel 1
python3 taller.py verificar J10
~~~

## Entradas y salidas
- ['dev.app', 'dev.app.api'] → true
- ['dev.app', 'dev.apple'] → false
- ['a', 'a'] → true
- ['org', 'dev.app'] → false

## Comprueba tu razonamiento
Feria desapareció al moverla fuera del paquete raíz. ¿Qué revisas primero?

<details><summary>Explicación tras intentarlo</summary>

El escaneo de componentes sigue la jerarquía de paquetes. El punto impide tratar prefijos parciales como ancestros.

[Solución de referencia](solucion/Main.java)
</details>
