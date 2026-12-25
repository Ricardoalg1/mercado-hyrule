# J32 · Después de registrar
Tablón de Tarrey · Intermedia · 18 min · 10.36.49

Post/Redirect/Get separa el envío del formulario de la página de confirmación. Los atributos flash pueden llevar un aviso hasta la siguiente petición.

## Ensayo guiado
var destino = java.net.URI.create("/reservas/8"); // Ruta del nuevo recurso
var resp = ResponseEntity.created(destino).build(); // Respuesta 201 con Location apuntando a la reserva

## Encargo
Construye la respuesta 303 para la ficha creada e imprime estado y Location separados por un espacio.

Abre curso/15/J32/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J32
python3 taller.py ejecutar J32 -- 73
python3 taller.py pista J32 --nivel 1
python3 taller.py verificar J32
~~~

## Entradas y salidas
- ['73'] → 303 /productos/73
- ['5'] → 303 /productos/5
- ['101'] → 303 /productos/101
- ['2'] → 303 /productos/2

## Comprueba tu razonamiento
¿Qué evita reenviar el formulario al actualizar el resultado?

<details><summary>Explicación tras intentarlo</summary>

La ubicación identifica la ficha. El navegador sigue la redirección con GET y refrescar esa vista evita repetir el alta.

[Solución de referencia](solucion/Main.java)
</details>
