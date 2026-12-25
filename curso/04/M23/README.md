# M23 · El precio de mañana
Ciudadela · Intermedia · 19 min · 10.36.49

En el mercado un reemplazo recibe la ficha completa. Si la dirección y el cuerpo discrepan en el ID, se rechaza la operación. Repetir los mismos valores mantiene el mismo estado.

## Ensayo guiado
var atributo = String.class.getAnnotation(Deprecated.class); // null si falta

## Encargo
Publica reemplazar con PUT /productos/{id}. El inspector compara una ruta enviada por consola con la plantilla HTTP.

Abre curso/04/M23/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M23
python3 taller.py ejecutar M23 -- '/productos/{id}'
python3 taller.py pista M23 --nivel 1
python3 taller.py verificar M23
~~~

## Entradas y salidas
- ['/productos/{id}'] → true
- ['/otro'] → false
- ['/'] → false

## Comprueba tu razonamiento
Elige la anotación del reemplazo completo.

<details><summary>Explicación tras intentarlo</summary>

La anotación del método vincula verbo y ruta. Conserva las llaves de las variables. La dirección identifica la ficha que se reemplaza. Repetir el mismo reemplazo deja el mismo estado final.

[Solución de referencia](solucion/Main.java)
</details>
