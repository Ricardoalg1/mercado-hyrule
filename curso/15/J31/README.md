# J31 · Vistas de Thymeleaf
Tablón de Tarrey · Intermedia · 16 min · 10.36.49

Un Controller puede devolver un nombre de vista y poblar el Model. Thymeleaf procesa la plantilla en el servidor. El controlador REST de Feria entrega datos.

## Ensayo guiado
String titulo = "Sol & Luna"; // El texto contiene un carácter reservado
String html = titulo.replace("&","&amp;"); // El navegador mostrará el signo, usa un escapador completo para datos generales

## Encargo
Escapa el nombre del puesto para insertarlo como texto HTML. Si falta, imprime vacío.

Abre curso/15/J31/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J31
python3 taller.py ejecutar J31 -- '<b>'
python3 taller.py pista J31 --nivel 1
python3 taller.py verificar J31
~~~

## Entradas y salidas
- ['<b>'] → &lt;b&gt;
- ['A&B'] → A&amp;B
- [] → vacío
- ['Link'] → Link

## Comprueba tu razonamiento
¿Qué devuelve una acción MVC que quiere resolver una plantilla?

<details><summary>Explicación tras intentarlo</summary>

Para texto HTML, los signos con significado especial se convierten en entidades. El contexto de un script o una URL requiere otras reglas.

[Solución de referencia](solucion/Main.java)
</details>
