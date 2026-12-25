# E21 · Colas de trabajo
Mensajeros de Hyrule · Avanzada · 15 min · 10.36.49

Los trabajadores compiten por tareas. Con entrega al menos una vez, un fallo entre guardar y confirmar puede repetir la tarea.

## Ensayo guiado
var escritos = new HashSet<String>(); // Simula una tabla de tareas aplicadas
escritos.add("ruta-5"); // Persistir antes de confirmar
boolean repetir = escritos.add("ruta-5"); // false al recibirla otra vez

## Encargo
Cada entrega id:ok o id:fallo indica si se persistió. Imprime los identificadores confirmados sin duplicados en orden de primera persistencia.

Abre curso/24/E21/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E21
python3 taller.py ejecutar E21 -- A:fallo A:ok A:ok
python3 taller.py pista E21 --nivel 1
python3 taller.py verificar E21
~~~

## Entradas y salidas
- ['A:fallo', 'A:ok', 'A:ok'] → [A]
- ['B:fallo'] → []
- ['B:ok', 'A:ok'] → [B, A]
- [] → []

## Comprueba tu razonamiento
¿Cuándo confirmarías el procesamiento de un recibo?

<details><summary>Explicación tras intentarlo</summary>

Un intento fallido debe admitir reentrega. Registra el ID únicamente después de persistir.

[Solución de referencia](solucion/Main.java)
</details>
