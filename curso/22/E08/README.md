# E08 · Entrega de contenido
Puestos de Kakariko · Avanzada · 14 min · 10.36.49

Una CDN acerca archivos públicos al viajero. Las imágenes con versión pueden almacenarse mucho tiempo mientras los recibos personales necesitan otra política.

## Ensayo guiado
String version = "v4"; // Revisión del plano
String url = "/mapa-"+version+".svg"; // El navegador busca mapa-v4.svg aunque conserve mapa-v3.svg

## Encargo
Produce una URL pública /assets/nombre?v=versión para iconos. Si el primer argumento es privado devuelve no-store. Siguen nombre y versión.

Abre curso/22/E08/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E08
python3 taller.py ejecutar E08 -- publico arco.svg 2
python3 taller.py pista E08 --nivel 1
python3 taller.py verificar E08
~~~

## Entradas y salidas
- ['publico', 'arco.svg', '2'] → /assets/arco.svg?v=2
- ['privado', 'r', '3'] → no-store
- ['publico', 'sal.png', '5'] → /assets/sal.png?v=5
- ['privado', 'ficha', '4'] → no-store

## Comprueba tu razonamiento
¿Qué recurso distribuirías con caché pública de larga duración?

<details><summary>Explicación tras intentarlo</summary>

La versión cambia la identidad de la imagen almacenada. Los datos de viajeros no deben pasar al caché público.

[Solución de referencia](solucion/Main.java)
</details>
