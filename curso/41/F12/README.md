# F12 · La reliquia perdida
El laboratorio de Hatelia · Intermedia · 15 min · 10.36.49

ResponseEntity.of convierte un Optional presente en una respuesta 200 y uno vacío en 404. Prueba el controlador con MockMvc y un repositorio de prueba que devuelva Optional.empty().

## Ensayo guiado
ResponseEntity.notFound().build() // respuesta 404

## Encargo
Convierte un Optional en estado HTTP. Solo el ID 7 existe.

Abre curso/41/F12/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F12
python3 taller.py ejecutar F12 -- 7
python3 taller.py pista F12 --nivel 1
python3 taller.py verificar F12
~~~

## Entradas y salidas
- ['7'] → 200
- ['0'] → 404
- ['4'] → 404

## Comprueba tu razonamiento
Si la reliquia no existe, ¿qué comprobación debe pasar?

<details><summary>Explicación tras intentarlo</summary>

ResponseEntity puede traducir una ausencia a 404 automáticamente. isNotFound() comprueba el 404. Prueba después con una reliquia existente e isOk() para cubrir el otro caso.

[Solución de referencia](solucion/Main.java)
</details>
