# M20 · Consultar el mostrador
Ciudadela · Intermedia · 19 min · 10.36.49

La ruta base /productos se combina con la anotación del método. Leer la lista no debe modificar el inventario. La identidad ya fue verificada por el filtro.

## Ensayo guiado
var atributo = String.class.getAnnotation(Deprecated.class); // null si falta

## Encargo
Publica lista con GET /productos. El inspector compara una ruta enviada por consola con la plantilla HTTP.

Abre curso/04/M20/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M20
python3 taller.py ejecutar M20 -- /productos
python3 taller.py pista M20 --nivel 1
python3 taller.py verificar M20
~~~

## Entradas y salidas
- ['/productos'] → true
- ['/otro'] → false
- ['/'] → false

## Comprueba tu razonamiento
Selecciona la anotación de lectura sin escribir @.

<details><summary>Explicación tras intentarlo</summary>

La anotación del método vincula verbo y ruta. Conserva las llaves de las variables. Una consulta GET al catálogo pide la colección. La misma ruta admite un alta con otro verbo.

[Solución de referencia](solucion/Main.java)
</details>
