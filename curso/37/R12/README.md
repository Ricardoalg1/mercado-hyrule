# R12 · La feria vuelve a abrir
El puente de Akkala · Avanzada · 16 min · 10.36.49

Cada protección cubre un fallo distinto. El circuito limita las llamadas al grafo, la salida pendiente conserva el trabajo y el identificador protege los efectos de una entrega repetida. El recibo y la preparación avanzan de forma independiente.

## Ensayo guiado
int inicial = 9, comprado = 2; // Se registra una venta
int actual = inicial - comprado; // Deben quedar siete
boolean duplicado = actual == inicial-2*comprado; // false, no hubo doble descuento

## Encargo
Tras abrir el circuito espera x segundos. Si y segundos ya bastan permite una sonda. Devuelve OPEN si sigue esperando o falla (z=0), CLOSED si la sonda pasa (z=1).

Abre curso/37/R12/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar R12
python3 taller.py ejecutar R12 -- 5 4 1
python3 taller.py pista R12 --nivel 1
python3 taller.py verificar R12
~~~

## Entradas y salidas
- ['5', '4', '1'] → OPEN
- ['5', '5', '1'] → CLOSED
- ['5', '8', '0'] → OPEN
- ['0', '0', '1'] → CLOSED

## Comprueba tu razonamiento
¿Qué evidencia demuestra que la misma venta se recuperó correctamente?

<details><summary>Explicación tras intentarlo</summary>

La pausa protege al servicio. Al terminar se permite una llamada de prueba y el resultado determina si retorna el tráfico.

[Solución de referencia](solucion/Main.java)
</details>
