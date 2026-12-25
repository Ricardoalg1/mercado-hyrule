# J51 · Elegir el modelo
Observatorio de Purah · Avanzada · 16 min · 10.36.49

El beneficio reactivo depende de la espera concurrente, de drivers compatibles y del coste de operar el sistema. Los hilos virtuales son otra opción para E/S bloqueante.

## Ensayo guiado
int[] tiempos = {10,12,16,250}; // Milisegundos ordenados
int p95 = tiempos[(int)Math.ceil(0.95*tiempos.length)-1]; // Por rango más cercano, 250 ms

## Encargo
Compara latencias p95 a igual carga. Recibes p95 MVC, p95 reactivo y errores reactivos. Prefiere reactivo solo si es más rápido y sin errores.

Abre curso/20/J51/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J51
python3 taller.py ejecutar J51 -- 120 80 0
python3 taller.py pista J51 --nivel 1
python3 taller.py verificar J51
~~~

## Entradas y salidas
- ['120', '80', '0'] → reactivo
- ['120', '80', '1'] → MVC
- ['70', '80', '0'] → MVC
- ['100', '100', '0'] → MVC

## Comprueba tu razonamiento
¿Qué medirías para comparar MVC con WebFlux?

<details><summary>Explicación tras intentarlo</summary>

Mantén la carga constante y descarta regresiones antes de comparar percentiles. Esta política mide el caso concreto.

[Solución de referencia](solucion/Main.java)
</details>
