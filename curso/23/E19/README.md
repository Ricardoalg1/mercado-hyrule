# E19 · Archivos y medios
Archivo de la Ciudadela · Avanzada · 17 min · 10.36.49

Los binarios grandes pueden vivir en almacenamiento de objetos con metadatos y permisos en la base. Una URL temporal concede acceso durante un periodo limitado.

## Ensayo guiado
String clave = "mapas/aldea-8.svg"; // Referencia duradera del plano
int expira = 1200 + 60; // El enlace temporal creado en el segundo 1200 vence en 1260

## Encargo
Identifica imágenes que quedaron sin fila. Cada argumento +id sube un objeto y =id confirma su referencia. Muestra los huérfanos ordenados.

Abre curso/23/E19/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E19
python3 taller.py ejecutar E19 -- +a +b =a
python3 taller.py pista E19 --nivel 1
python3 taller.py verificar E19
~~~

## Entradas y salidas
- ['+a', '+b', '=a'] → [b]
- ['+a', '=a'] → []
- [] → []
- ['+z', '+a'] → [a, z]

## Comprueba tu razonamiento
¿Qué guardas como referencia duradera de una imagen privada?

<details><summary>Explicación tras intentarlo</summary>

Conserva los candidatos subidos y retira los que estén referenciados antes de planear la limpieza.

[Solución de referencia](solucion/Main.java)
</details>
