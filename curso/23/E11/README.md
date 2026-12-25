# E11 · Motores de almacenamiento
Archivo de la Ciudadela · Avanzada · 15 min · 10.36.49

Un árbol B+ mantiene páginas ordenadas. Un diseño LSM acumula escrituras y compacta archivos ordenados en segundo plano. Ambos trasladan costes a fases diferentes.

## Ensayo guiado
int escritos = 30, reescritos = 60; // MB de entrada y de compactación
double factor = (escritos+reescritos)/(double) escritos; // El almacenamiento escribe tres veces la entrada

## Encargo
Compacta registros clave:valor en orden cronológico. Conserva la última versión de cada clave y muestra el mapa ordenado.

Abre curso/23/E11/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E11
python3 taller.py ejecutar E11 -- A:1 A:2
python3 taller.py pista E11 --nivel 1
python3 taller.py verificar E11
~~~

## Entradas y salidas
- ['A:1', 'A:2'] → {A=2}
- ['B:1', 'A:4'] → {A=4, B=1}
- [] → {}
- ['X:3', 'X:9', 'X:2'] → {X=2}

## Comprueba tu razonamiento
¿Qué puede provocar picos de E/S al fusionar segmentos LSM?

<details><summary>Explicación tras intentarlo</summary>

La versión más reciente reemplaza a las anteriores al recorrer las escrituras desde la más antigua.

[Solución de referencia](solucion/Main.java)
</details>
