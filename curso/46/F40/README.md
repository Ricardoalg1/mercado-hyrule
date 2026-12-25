# F40 · El archivo privado
Guardia de la ciudadela · Intermedia · 13 min · 10.36.49

Un UUID difícil de adivinar no autoriza su lectura. Verifica el dueño usando la identidad ya autenticada.

## Ensayo guiado
Optional.of(7).filter(n -> n>8).isPresent() // false

## Encargo
Entrega el pedido únicamente cuando coincidan comprador y principal de la sesión.

Abre curso/46/F40/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F40
python3 taller.py ejecutar F40 -- Link Link
python3 taller.py pista F40 --nivel 1
python3 taller.py verificar F40
~~~

## Entradas y salidas
- ['Link', 'Link'] → true
- ['Link', 'Zelda'] → false
- ['Link', 'link'] → false

## Comprueba tu razonamiento
¿Qué método de Principal proporciona el nombre?

<details><summary>Explicación tras intentarlo</summary>

La identidad debe provenir de la sesión verificada. La comparación se hace en el servidor. Una consulta ajena y una inexistente responden 404 en esta API.

[Solución de referencia](solucion/Main.java)
</details>
