# F08 · Catálogo de arcos
El laboratorio de Hatelia · Intermedia · 18 min · 10.36.49

@RestController permite devolver datos en la respuesta. @GetMapping enlaza un método con una consulta HTTP. Con Spring Web y Jackson, un registro se puede enviar como JSON.

## Ensayo guiado
var atributo = String.class.getAnnotation(Deprecated.class); // null si falta

## Encargo
Publica arco con GET /bow. El inspector compara una ruta enviada por consola con la plantilla HTTP.

Abre curso/41/F08/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F08
python3 taller.py ejecutar F08 -- /bow
python3 taller.py pista F08 --nivel 1
python3 taller.py verificar F08
~~~

## Entradas y salidas
- ['/bow'] → true
- ['/otro'] → false
- ['/'] → false

## Comprueba tu razonamiento
¿Qué petición consulta el arco?

<details><summary>Explicación tras intentarlo</summary>

La anotación del método vincula verbo y ruta. Conserva las llaves de las variables. GET /bow devuelve un objeto con name y price. El nombre de la clase no añade una ruta.

[Solución de referencia](solucion/Main.java)
</details>
