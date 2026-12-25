# N15 · Pilas y colas
Santuario de Lanayru · Intermedia · 15 min · 10.36.49

Una pila devuelve primero lo más reciente y una cola atiende al más antiguo. ArrayDeque admite ambos extremos con coste amortizado O(1). Evita null porque poll lo emplea para indicar ausencia.

## Ensayo guiado
[A,B,C] → retirar primero deja [B,C], retirar último deja [A,B].

## Encargo
Recibe pila o cola y después los viajeros. Muestra el siguiente o null si falta.

Abre curso/62/N15/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N15
python3 taller.py ejecutar N15 -- pila A B
python3 taller.py pista N15 --nivel 1
python3 taller.py verificar N15
~~~

## Entradas y salidas
- ['pila', 'A', 'B'] → B
- ['cola', 'A', 'B'] → A
- ['cola'] → null

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['pila', 'A', 'B']?

<details><summary>Explicación tras intentarlo</summary>

La inserción se hizo por el final. Decide desde qué extremo retirar. Una pila devuelve primero lo más reciente y una cola atiende al más antiguo. ArrayDeque admite ambos extremos con coste amortizado O(1). Evita null porque poll lo emplea para indicar ausencia.

[Solución de referencia](solucion/Main.java)
</details>
