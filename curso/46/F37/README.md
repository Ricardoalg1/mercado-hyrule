# F37 · La puerta exterior
Guardia de la ciudadela · Intermedia · 14 min · 10.36.49

Define primero las rutas públicas, después los permisos específicos. Cierra por defecto cualquier ruta que falte.

## Ensayo guiado
"/a/b".startsWith("/a/") // true

## Encargo
Abre /health, exige sesión para /api/ y deniega el resto. Recibe ruta y sesión booleana.

Abre curso/46/F37/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F37
python3 taller.py ejecutar F37 -- /health false
python3 taller.py pista F37 --nivel 1
python3 taller.py verificar F37
~~~

## Entradas y salidas
- ['/health', 'false'] → true
- ['/api/a', 'false'] → false
- ['/api/a', 'true'] → true
- ['/otra', 'true'] → false

## Comprueba tu razonamiento
¿Qué método deniega el resto?

<details><summary>Explicación tras intentarlo</summary>

La primera regla coincidente decide el acceso. Cierra las rutas desconocidas. El orden importa. Una regla pública demasiado amplia puede impedir que se aplique una más restrictiva.

[Solución de referencia](solucion/Main.java)
</details>
