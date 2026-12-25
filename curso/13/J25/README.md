# J25 · Diagnóstico de condiciones
Torre de Akkala · Intermedia · 17 min · 10.36.49

El informe de condiciones distingue coincidencias y requisitos ausentes. Actuator ofrece información operativa y requiere controlar qué se expone y quién puede verlo.

## Ensayo guiado
var loader = ClassLoader.getSystemClassLoader(); // Cargador de la aplicación
var clase = loader.getResource("java/lang/String.class"); // Localiza el recurso sin ejecutar su constructor

## Encargo
Devuelve el primer nombre de clase que no encuentre Spring. Escribe listo si están todas.

Abre curso/13/J25/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J25
python3 taller.py ejecutar J25 -- java.lang.Long foo.Bar
python3 taller.py pista J25 --nivel 1
python3 taller.py verificar J25
~~~

## Entradas y salidas
- ['java.lang.Long', 'foo.Bar'] → foo.Bar
- ['java.lang.Object'] → listo
- ['uno.A', 'dos.B'] → uno.A
- [] → listo

## Comprueba tu razonamiento
¿Cómo investigas una autoconfiguración sin publicar su diagnóstico?

<details><summary>Explicación tras intentarlo</summary>

El informe de condiciones examina dependencias opcionales. La búsqueda corta al encontrar la primera ausente.

[Solución de referencia](solucion/Main.java)
</details>
