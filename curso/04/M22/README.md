# M22 · Un escudo en la vitrina
Ciudadela · Intermedia · 15 min · 10.36.49

Una creación exitosa devuelve 201 y permite recuperar el nuevo producto a través de la cabecera Location. Una clave repetida produce un conflicto en este mercado.

## Ensayo guiado
java.net.URI.create("/arcos/5") // URI relativa

## Encargo
Crea una respuesta 201 con la cabecera Location del nuevo producto, usando el ID recibido.

Abre curso/04/M22/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M22
python3 taller.py ejecutar M22 -- 73
python3 taller.py pista M22 --nivel 1
python3 taller.py verificar M22
~~~

## Entradas y salidas
- ['73'] → /productos/73
- ['4'] → /productos/4
- ['12'] → /productos/12

## Comprueba tu razonamiento
Construye la respuesta que anuncia la creación del escudo.

<details><summary>Explicación tras intentarlo</summary>

created configura el estado y conserva la URI dentro de la cabecera. La respuesta 201 indica que el alta creó un recurso. Location permite volver a consultarlo por su ID.

[Solución de referencia](solucion/Main.java)
</details>
