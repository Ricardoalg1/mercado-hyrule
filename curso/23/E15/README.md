# E15 · Identificadores globales
Archivo de la Ciudadela · Avanzada · 15 min · 10.36.49

Un UUID aleatorio puede generarse sin coordinación central. Una secuencia local repetida en cada puesto no es global. Un identificador no otorga permisos.

## Ensayo guiado
var id = UUID.randomUUID(); // Crea la identidad de la expedición
String ruta = "/viajes/"+id; // Todos sus reintentos deben conservar esa identidad

## Encargo
Genera x identificadores UUID aleatorios e imprime cuántos son distintos.

Abre curso/23/E15/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E15
python3 taller.py ejecutar E15 -- 10
python3 taller.py pista E15 --nivel 1
python3 taller.py verificar E15
~~~

## Entradas y salidas
- ['10'] → 10
- ['0'] → 0
- ['1'] → 1
- ['150'] → 150

## Comprueba tu razonamiento
¿Qué evita que dos nodos empiecen ambos con el pedido 1 sin un contador compartido?

<details><summary>Explicación tras intentarlo</summary>

Generar los valores por separado y observar su cardinalidad es un experimento. Un conjunto pequeño sin repeticiones no demuestra unicidad universal.

[Solución de referencia](solucion/Main.java)
</details>
