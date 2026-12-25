# D11 · Agregaciones y reintentos
La caja de Tarrey · Avanzada · 17 min · 10.36.49

La agrupación por destino suma documentos e importes. Si se pierde una respuesta, repetir la misma clave y contenido devuelve la venta anterior sin volver a descontar.

## Ensayo guiado
db.ejemplo.aggregate([{$group:{_id:"$zona", total:{$sum:"$rupias"}}}]) // Agrupa por zona y suma rupias de sus documentos

## Encargo
Agrupa recibos id:aldea por destino y cuenta los de cada aldea una sola vez por ID. Devuelve el mapa ordenado.

Abre curso/33/D11/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar D11
python3 taller.py ejecutar D11 -- 1:A 1:A 2:A
python3 taller.py pista D11 --nivel 1
python3 taller.py verificar D11
~~~

## Entradas y salidas
- ['1:A', '1:A', '2:A'] → {A=2}
- ['1:T', '2:A'] → {A=1, T=1}
- [] → {}
- ['3:K'] → {K=1}

## Comprueba tu razonamiento
¿Qué debe ocurrir al repetir la misma clave con otra cantidad?

<details><summary>Explicación tras intentarlo</summary>

Deduplica primero por clave del documento. Después, cada recibo contribuye una vez a la agrupación por destino.

[Solución de referencia](solucion/Main.java)
</details>
