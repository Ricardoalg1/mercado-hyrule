# J48 · De la terminal al IDE
Astillero de Lurelin · Avanzada · 14 min · 10.36.49

Un IDE puede invocar las mismas tareas Maven que la terminal. El objetivo spring-boot:build-image utiliza buildpacks y un motor de contenedores disponible.

## Ensayo guiado
String referencia = "tienda:v2"; // Una etiqueta puede cambiar
boolean incluyeDigest = referencia.contains("@sha256:"); // false, falta identidad por contenido

## Encargo
Comprueba que la referencia de imagen termine en @sha256: y 64 dígitos hexadecimales minúsculos. Esta validación solo revisa el formato.

Abre curso/19/J48/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J48
python3 taller.py ejecutar J48 -- app@sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa
python3 taller.py pista J48 --nivel 1
python3 taller.py verificar J48
~~~

## Entradas y salidas
- ['app@sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa'] → true
- ['app:1'] → false
- ['app@sha256:abc'] → false
- ['app@sha256:0000000000000000000000000000000000000000000000000000000000000000'] → true

## Comprueba tu razonamiento
¿Qué identifica exactamente una imagen publicada aunque se mueva una etiqueta?

<details><summary>Explicación tras intentarlo</summary>

Una etiqueta puede cambiar de destino. Un identificador con algoritmo y longitud definidos permite fijar la referencia.

[Solución de referencia](solucion/Main.java)
</details>
