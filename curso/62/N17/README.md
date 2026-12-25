# N17 · Árboles del bosque
Santuario de Lanayru · Intermedia · 19 min · 10.36.49

Un árbol de búsqueda conserva valores menores a la izquierda y mayores a la derecha. Cada comparación selecciona una rama. El coste O(h) depende de la altura y puede llegar a O(n).

## Ensayo guiado
Buscar 6 en 4 → derecha 8 → izquierda 6 da verdadero.

## Encargo
Consulta si existe un ID en el árbol con raíz 5 e hijos 2 y 9.

Abre curso/62/N17/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N17
python3 taller.py ejecutar N17 -- 5
python3 taller.py pista N17 --nivel 1
python3 taller.py verificar N17
~~~

## Entradas y salidas
- ['5'] → true
- ['2'] → true
- ['9'] → true
- ['3'] → false

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['5']?

<details><summary>Explicación tras intentarlo</summary>

Finaliza al encontrar el valor o llegar a un enlace vacío. Un árbol de búsqueda conserva valores menores a la izquierda y mayores a la derecha. Cada comparación selecciona una rama. El coste O(h) depende de la altura y puede llegar a O(n).

[Solución de referencia](solucion/Main.java)
</details>
