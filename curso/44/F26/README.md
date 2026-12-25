# F26 · Peticiones del mercado
Mostrador de Hatelia · Intermedia · 19 min · 10.36.49

Usa POST para enviar un cuerpo JSON y calcular una cotización. La operación no necesita crear un pedido.

## Ensayo guiado
var atributo = String.class.getAnnotation(Deprecated.class); // null si falta

## Encargo
Publica cotizar con POST /api/quotes. El inspector compara una ruta enviada por consola con la plantilla HTTP.

Abre curso/44/F26/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F26
python3 taller.py ejecutar F26 -- /api/quotes
python3 taller.py pista F26 --nivel 1
python3 taller.py verificar F26
~~~

## Entradas y salidas
- ['/api/quotes'] → true
- ['/otro'] → false
- ['/'] → false

## Comprueba tu razonamiento
¿Qué petición coincide?

<details><summary>Explicación tras intentarlo</summary>

La anotación del método vincula verbo y ruta. Conserva las llaves de las variables. La ruta de la clase y el verbo del método forman el contrato.

[Solución de referencia](solucion/Main.java)
</details>
