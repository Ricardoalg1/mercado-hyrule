# F29 · Mercancía desconocida
Mostrador de Hatelia · Intermedia · 16 min · 10.36.49

Un identificador con formato correcto puede no estar en el catálogo. Devuelve un estado que identifique la ausencia.

## Ensayo guiado
HttpStatus.CONFLICT.value() // 409

## Encargo
Para un ID desconocido devuelve el estado de ResponseStatusException. Solo existe 7.

Abre curso/44/F29/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F29
python3 taller.py ejecutar F29 -- 7
python3 taller.py pista F29 --nivel 1
python3 taller.py verificar F29
~~~

## Entradas y salidas
- ['7'] → 200
- ['4'] → 404
- ['0'] → 404

## Comprueba tu razonamiento
¿Qué estado recibe el cliente?

<details><summary>Explicación tras intentarlo</summary>

Una ficha bien solicitada puede no existir. 404 distingue un producto inexistente de un cuerpo que no se puede interpretar.

[Solución de referencia](solucion/Main.java)
</details>
