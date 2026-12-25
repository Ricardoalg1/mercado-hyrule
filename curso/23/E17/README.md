# E17 · Consenso y liderazgo
Archivo de la Ciudadela · Avanzada · 15 min · 10.36.49

Un grupo de consenso por mayoría necesita votos suficientes para elegir líder y confirmar entradas. Un líder aislado no debe comprometer escrituras por su cuenta.

## Ensayo guiado
int nodos = 7; // Miembros del grupo
int quorum = nodos / 2 + 1; // Cuatro votos forman mayoría
int margen = nodos - quorum; // Con tres ausentes aún se puede votar

## Encargo
Decide si y votos de x miembros constituyen mayoría estricta.

Abre curso/23/E17/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E17
python3 taller.py ejecutar E17 -- 5 3
python3 taller.py pista E17 --nivel 1
python3 taller.py verificar E17
~~~

## Entradas y salidas
- ['5', '3'] → true
- ['5', '2'] → false
- ['4', '2'] → false
- ['1', '1'] → true

## Comprueba tu razonamiento
Con cinco votantes, ¿cuál es la mayoría mínima?

<details><summary>Explicación tras intentarlo</summary>

Dos mayorías estrictas se solapan. Empatar con la mitad no basta.

[Solución de referencia](solucion/Main.java)
</details>
