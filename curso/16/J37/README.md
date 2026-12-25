# J37 · R2DBC y H2
Río Zora · Avanzada · 17 min · 10.36.49

R2DBC utiliza un driver reactivo. R2dbcEntityTemplate ofrece operaciones de datos y un repositorio reactivo devuelve publicadores. Las transacciones reactivas dependen del contexto de la cadena.

## Ensayo guiado
var nombre = Mono.justOrEmpty(Optional.<String>empty()); // Termina sin elemento
nombre.defaultIfEmpty("Anónimo").subscribe(System.out::println); // El suscriptor recibe Anónimo

## Encargo
Modela una búsqueda asíncrona con Mono.justOrEmpty sobre el repositorio de memoria. Muestra el artículo o ausente.

Abre curso/16/J37/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J37
python3 taller.py ejecutar J37 -- 73
python3 taller.py pista J37 --nivel 1
python3 taller.py verificar J37
~~~

## Entradas y salidas
- ['73'] → escudo
- ['12'] → ausente
- ['1'] → leche
- ['2'] → ausente

## Comprueba tu razonamiento
¿Qué preserva la composición para guardar tras una búsqueda asíncrona?

<details><summary>Explicación tras intentarlo</summary>

Una consulta de cero o una fila puede completar sin emitir datos. Sustituye la señal vacía antes de materializar el resultado.

[Solución de referencia](solucion/Main.java)
</details>
