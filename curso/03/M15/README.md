# M15 · Dos tenderos, una casilla
Hatelia · Intermedia · 16 min · 10.36.49

Consultar si una clave existe y luego insertar deja una ventana para que otro hilo intervenga. ConcurrentHashMap ofrece una sola operación atómica que devuelve el valor anterior o null.

## Ensayo guiado
var anterior = mapa.putIfAbsent("arco",4); // null si se insertó

## Encargo
Registra los precios sucesivos de un mismo escudo sin sobrescribir el primero. Si no hay ofertas devuelve vacío.

Abre curso/03/M15/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M15
python3 taller.py ejecutar M15 -- 30 32
python3 taller.py pista M15 --nivel 1
python3 taller.py verificar M15
~~~

## Entradas y salidas
- ['30', '32'] → 30
- ['8', '2', '6'] → 8
- [] → vacío

## Comprueba tu razonamiento
Evita que una segunda alta sustituya la primera.

<details><summary>Explicación tras intentarlo</summary>

La consulta y la escritura deben constituir una única operación atómica. Una única operación intenta reservar la casilla. Si ya había una ficha conserva la anterior y devuelve su valor.

[Solución de referencia](solucion/Main.java)
</details>
