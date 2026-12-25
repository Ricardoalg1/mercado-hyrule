# J17 · Alta y reemplazo
Mercado de la Ciudadela · Intermedia · 16 min · 10.36.49

POST sobre la colección crea una ficha en este contrato. PUT sobre su URI reemplaza el estado indicado. La idempotencia se refiere al efecto previsto.

## Ensayo guiado
var camas = new HashMap<Integer,String>(); // Una ficha por habitación
camas.put(8,"libre"); // Hay una entrada
camas.put(8,"reservada"); // Cambia el estado, se mantiene una entrada

## Encargo
Crea la ficha 73 con el primer precio y reemplázala con los siguientes. Imprime tamaño/precio final.

Abre curso/11/J17/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J17
python3 taller.py ejecutar J17 -- 30 32 32
python3 taller.py pista J17 --nivel 1
python3 taller.py verificar J17
~~~

## Entradas y salidas
- ['30', '32', '32'] → 1/32
- ['2'] → 1/2
- ['10', '5'] → 1/5
- ['2', '2'] → 1/2

## Comprueba tu razonamiento
¿Qué confirma el alta del ID 73?

<details><summary>Explicación tras intentarlo</summary>

Escribir bajo la misma clave reemplaza el estado anterior. Repetir PUT conserva el tamaño.

[Solución de referencia](solucion/Main.java)
</details>
