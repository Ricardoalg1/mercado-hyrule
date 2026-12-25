# N26 · Profiling por muestreo
Laboratorio de Akkala · Avanzada · 15 min · 10.36.49

Un perfil de CPU muestrea pilas para estimar dónde pasa tiempo el programa. Una muestra no equivale a una invocación. Usa datos representativos después del calentamiento y confirma la mejora repitiendo la medición.

## Ensayo guiado
Si 1 de 4 muestras corresponde a leer, esa operación representa un 25 %.

## Encargo
Recibe muestras del método en ejecución. Muestra el porcentaje entero ocupado por cotizar. Sin muestras devuelve cero.

Abre curso/64/N26/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N26
python3 taller.py ejecutar N26 -- cotizar listar cotizar
python3 taller.py pista N26 --nivel 1
python3 taller.py verificar N26
~~~

## Entradas y salidas
- ['cotizar', 'listar', 'cotizar'] → 66
- ['listar'] → 0
- ['cotizar'] → 100
- [] → 0

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['cotizar', 'listar', 'cotizar']?

<details><summary>Explicación tras intentarlo</summary>

Multiplica antes de dividir para conservar precisión con enteros. Un perfil de CPU muestrea pilas para estimar dónde pasa tiempo el programa. Una muestra no equivale a una invocación. Usa datos representativos después del calentamiento y confirma la mejora repitiendo la medición.

[Solución de referencia](solucion/Main.java)
</details>
