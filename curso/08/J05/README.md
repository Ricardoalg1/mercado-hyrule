# J05 · Cien viajeros
Kakariko · Intermedia · 22 min · 10.36.49

Los hilos virtuales de Java 21 facilitan muchas tareas que esperan E/S. El acceso al último escudo todavía necesita una operación atómica.

## Ensayo guiado
var libre = new java.util.concurrent.atomic.AtomicBoolean(true); // Hay un asiento
boolean a = libre.compareAndSet(true,false); // El primer viajero recibe true y ocupa el asiento
boolean b = libre.compareAndSet(true,false); // El siguiente recibe false

## Encargo
Lanza x solicitudes en hilos virtuales que compiten por un escudo. Imprime el número de confirmaciones al terminar todos.

Abre curso/08/J05/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J05
python3 taller.py ejecutar J05 -- 100
python3 taller.py pista J05 --nivel 1
python3 taller.py verificar J05
~~~

## Entradas y salidas
- ['100'] → 1
- ['0'] → 0
- ['8'] → 1
- ['1'] → 1

## Comprueba tu razonamiento
¿Qué protege el último escudo dentro de una sola instancia de Lote?

<details><summary>Explicación tras intentarlo</summary>

Una transición atómica de disponible a vendido permite un ganador. Cerrar el ejecutor espera a cada viajero.

[Solución de referencia](solucion/Main.java)
</details>
