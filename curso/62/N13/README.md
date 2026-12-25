# N13 · Ordenamiento por inserción
Santuario de Lanayru · Intermedia · 19 min · 10.36.49

La porción de la izquierda ya está ordenada. Desplaza los valores mayores que la clave y rellena el hueco. El algoritmo usa espacio adicional O(1) y tiempo O(n²) en el peor caso.

## Ensayo guiado
[3,7,5] → guarda 5 → desplaza 7 → [3,5,7]

## Encargo
Ordena las ofertas sin usar sort. Conserva duplicados.

Abre curso/62/N13/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N13
python3 taller.py ejecutar N13 -- 4 1 4 2
python3 taller.py pista N13 --nivel 1
python3 taller.py verificar N13
~~~

## Entradas y salidas
- ['4', '1', '4', '2'] → [1, 2, 4, 4]
- [] → []
- ['8', '5', '1'] → [1, 5, 8]

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['4', '1', '4', '2']?

<details><summary>Explicación tras intentarlo</summary>

Guarda la clave antes de desplazar para no perderla. La porción de la izquierda ya está ordenada. Desplaza los valores mayores que la clave y rellena el hueco. El algoritmo usa espacio adicional O(1) y tiempo O(n²) en el peor caso.

[Solución de referencia](solucion/Main.java)
</details>
