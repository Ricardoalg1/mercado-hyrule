# F09 · Localiza un santuario
El laboratorio de Hatelia · Intermedia · 18 min · 10.36.49

Las llaves reservan un segmento de la URL. El parámetro necesita una anotación que lea ese segmento. Para parámetros después de ? se usa @RequestParam.

## Ensayo guiado
var atributo = String.class.getAnnotation(Deprecated.class); // null si falta

## Encargo
Vincula el segmento id al parámetro e inspecciona su nombre.

Abre curso/41/F09/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F09
python3 taller.py ejecutar F09 -- id
python3 taller.py pista F09 --nivel 1
python3 taller.py verificar F09
~~~

## Entradas y salidas
- ['id'] → true
- ['nombre'] → false
- ['ID'] → false

## Comprueba tu razonamiento
Completa la anotación sin @ para que GET /shrines/7 devuelva Shrine 7.

<details><summary>Explicación tras intentarlo</summary>

El nombre debe coincidir con el segmento entre llaves. @PathVariable("id") toma el 7 de la ruta y Spring lo convierte a int.

[Solución de referencia](solucion/Main.java)
</details>
