# F55 · Doble de prueba
Prueba de la ciudadela · Intermedia · 18 min · 10.36.49

Aísla Pricing con un catálogo controlado. Compara el resultado exacto para detectar regresiones.

## Ensayo guiado
assertEquals(7,3+4); // pasa

## Encargo
Escribe una aserción JUnit para el total de precio por cantidad. El tercer argumento representa la salida del servicio.

Abre curso/49/F55/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F55
python3 taller.py ejecutar F55 -- 40 3 120
python3 taller.py pista F55 --nivel 1
python3 taller.py verificar F55
~~~

## Entradas y salidas
- ['40', '3', '120'] → pasa
- ['40', '3', '100'] → falla
- ['5', '2', '10'] → pasa

## Comprueba tu razonamiento
Escribe el total que debe verificar la prueba.

<details><summary>Explicación tras intentarlo</summary>

Primero el resultado esperado y después el real. Una aserción debe detectar un servicio roto. Tres arcos de 40 cuestan 120. No es necesario iniciar el contenedor Spring para este cálculo.

[Solución de referencia](solucion/Main.java)
</details>
