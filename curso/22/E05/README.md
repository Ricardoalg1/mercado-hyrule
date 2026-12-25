# E05 · Balanceo
Puestos de Kakariko · Avanzada · 15 min · 10.36.49

Round robin reparte peticiones por turnos. Cuando unas compras duran mucho más que otras puede acumular trabajo en un nodo aunque reciba el mismo número.

## Ensayo guiado
int[] carga = {4,1,3}; // Conexiones por torre
int menor = Arrays.stream(carga).min().getAsInt(); // La segunda torre tiene una sola
carga[1]++; // Tras asignarla, quedan 4, 2 y 3

## Encargo
Elige el índice desde cero del servidor con menos conexiones. Desempata por orden de llegada.

Abre curso/22/E05/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E05
python3 taller.py ejecutar E05 -- 8 2 5
python3 taller.py pista E05 --nivel 1
python3 taller.py verificar E05
~~~

## Entradas y salidas
- ['8', '2', '5'] → 1
- ['4', '4'] → 0
- ['9', '3', '0'] → 2
- ['2'] → 0

## Comprueba tu razonamiento
¿Qué estrategia usa el número de conexiones abiertas como señal?

<details><summary>Explicación tras intentarlo</summary>

Inicializa con el primer servidor y reemplaza la elección únicamente si la carga disminuye.

[Solución de referencia](solucion/Main.java)
</details>
