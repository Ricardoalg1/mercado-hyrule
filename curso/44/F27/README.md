# F27 · La orden escrita
Mostrador de Hatelia · Intermedia · 19 min · 10.36.49

Recibe artículo y unidades. El servidor calcula el precio y conserva el control de la identidad.

## Ensayo guiado
var atributo = String.class.getAnnotation(Deprecated.class); // null si falta

## Encargo
Enlaza el DTO con el cuerpo y comprueba su posición entre los parámetros.

Abre curso/44/F27/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F27
python3 taller.py ejecutar F27 -- 0
python3 taller.py pista F27 --nivel 1
python3 taller.py verificar F27
~~~

## Entradas y salidas
- ['0'] → false
- ['1'] → true
- ['2'] → false

## Comprueba tu razonamiento
¿Qué anotación lee el JSON? Omite @.

<details><summary>Explicación tras intentarlo</summary>

La anotación indica al convertidor qué parámetro se carga desde JSON. El convertidor transforma el cuerpo en Cart. Los precios nunca se toman del cliente.

[Solución de referencia](solucion/Main.java)
</details>
