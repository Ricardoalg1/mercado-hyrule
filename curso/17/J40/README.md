# J40 · Prueba por capa web
Sala de desafíos · Avanzada · 17 min · 10.36.49

WebMvcTest carga componentes de MVC y permite probar el contrato con MockMvc. Los colaboradores fuera del recorte deben proporcionarse explícitamente.

## Ensayo guiado
var r = ResponseEntity.noContent().build(); // Un borrado correcto no necesita cuerpo
int codigo = r.getStatusCode().value(); // Devuelve 204

## Encargo
Para un porcentaje x crea una ResponseEntity con estado 200 en [0,100] o 400 si está fuera. Imprime el estado.

Abre curso/17/J40/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J40
python3 taller.py ejecutar J40 -- 101
python3 taller.py pista J40 --nivel 1
python3 taller.py verificar J40
~~~

## Entradas y salidas
- ['101'] → 400
- ['0'] → 200
- ['100'] → 200
- ['-1'] → 400

## Comprueba tu razonamiento
¿Qué fallo puede encontrar una prueba MVC con validación activa?

<details><summary>Explicación tras intentarlo</summary>

El contrato admite los extremos. La prueba de la respuesta es independiente del almacenamiento.

[Solución de referencia](solucion/Main.java)
</details>
