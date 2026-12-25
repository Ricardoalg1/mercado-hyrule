# E04 · Escala vertical y horizontal
Puestos de Kakariko · Avanzada · 16 min · 10.36.49

Una máquina más potente aumenta la capacidad de un puesto. Más réplicas distribuyen trabajo si no compiten por otro recurso ya saturado.

## Ensayo guiado
int servidores = 3 * 60; // Tres réplicas con capacidad conjunta de 180
int salida = Math.min(servidores,100); // El depósito común limita la salida a 100

## Encargo
Devuelve el máximo caudal con x puestos de capacidad y y almacén compartido de capacidad z, sin caché.

Abre curso/22/E04/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E04
python3 taller.py ejecutar E04 -- 3 80 120
python3 taller.py pista E04 --nivel 1
python3 taller.py verificar E04
~~~

## Entradas y salidas
- ['3', '80', '120'] → 120
- ['1', '80', '120'] → 80
- ['0', '80', '120'] → 0
- ['5', '100', '120'] → 120

## Comprueba tu razonamiento
Con 240/s, tres puestos de 80, cero aciertos y almacén de 120/s, ¿qué aporta un cuarto puesto?

<details><summary>Explicación tras intentarlo</summary>

La etapa más lenta impone el límite global. Aumentar el número de puestos solo mejora la primera etapa.

[Solución de referencia](solucion/Main.java)
</details>
