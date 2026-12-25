# D07 · Primer acceso y acierto
El mapa de Beedle · Avanzada · 16 min · 10.36.49

La aplicación busca una clave por destino. Cuando falta, pide la ruta a Neo4j y almacena su respuesta en Redis durante un minuto.

## Ensayo guiado
GET ejemplo:posada // Si la clave no existe, la lectura devuelve ausencia
SET ejemplo:posada lago EX 20 // Guarda lago por veinte segundos
GET ejemplo:posada // Una lectura inmediata devuelve lago

## Encargo
Simula lecturas de destinos con caché inicialmente vacía y sin caducidad. Imprime la secuencia de orígenes grafo o cache separados por comas.

Abre curso/32/D07/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar D07
python3 taller.py ejecutar D07 -- T T
python3 taller.py pista D07 --nivel 1
python3 taller.py verificar D07
~~~

## Entradas y salidas
- ['T', 'T'] → grafo,cache
- ['T', 'A', 'T'] → grafo,grafo,cache
- ['K'] → grafo
- ['K', 'K', 'K'] → grafo,cache,cache

## Comprueba tu razonamiento
¿Qué origen debe indicar la segunda consulta inmediata?

<details><summary>Explicación tras intentarlo</summary>

Un destino se consulta en origen solo al primer acceso. Set.add informa si la clave era nueva.

[Solución de referencia](solucion/Main.java)
</details>
