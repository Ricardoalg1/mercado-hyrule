# N16 · Listas enlazadas
Santuario de Lanayru · Intermedia · 18 min · 10.36.49

Cada nodo conoce un valor y el enlace al siguiente. Recorrer n nodos cuesta O(n). Insertar por la cabeza cuesta O(1). Si necesitas acceso por índice frecuente, considera ArrayList.

## Ensayo guiado
Norte → null se convierte en Sur → Norte → null

## Encargo
Inserta cada nombre al principio de la cadena y después imprime el recorrido.

Abre curso/62/N16/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N16
python3 taller.py ejecutar N16 -- a b c
python3 taller.py pista N16 --nivel 1
python3 taller.py verificar N16
~~~

## Entradas y salidas
- ['a', 'b', 'c'] → [c, b, a]
- [] → []
- ['a'] → [a]

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['a', 'b', 'c']?

<details><summary>Explicación tras intentarlo</summary>

Conserva el enlace al inicio previo en el nuevo nodo. Cada nodo conoce un valor y el enlace al siguiente. Recorrer n nodos cuesta O(n). Insertar por la cabeza cuesta O(1). Si necesitas acceso por índice frecuente, considera ArrayList.

[Solución de referencia](solucion/Main.java)
</details>
