# N03 · Matriz del santuario
Torre de la Meseta · Inicial · 15 min · 10.36.49

Una matriz Java es un arreglo de filas. Cada fila tiene longitud propia y ambos índices comienzan en cero. El primer índice elige la fila y el segundo la columna.

## Ensayo guiado
int[][] mapa={{2,3},{5,6}};
System.out.println(mapa[1][0]); // 5

## Encargo
Lee por fila y columna la sala solicitada. Usa coordenadas entre cero y uno.

Abre curso/60/N03/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N03
python3 taller.py ejecutar N03 -- 0 1
python3 taller.py pista N03 --nivel 1
python3 taller.py verificar N03
~~~

## Entradas y salidas
- ['0', '1'] → 4
- ['1', '0'] → 3
- ['1', '1'] → 9

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['0', '1']?

<details><summary>Explicación tras intentarlo</summary>

Intercambiar los índices cambia las celdas que están fuera de la diagonal. Una matriz Java es un arreglo de filas. Cada fila tiene longitud propia y ambos índices comienzan en cero. El primer índice elige la fila y el segundo la columna.

[Solución de referencia](solucion/Main.java)
</details>
