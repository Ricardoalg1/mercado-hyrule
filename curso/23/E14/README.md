# E14 · Hash consistente
Archivo de la Ciudadela · Avanzada · 16 min · 10.36.49

En un anillo, cada clave se asigna al primer nodo en sentido horario. Añadir un nodo mueve un tramo. Los nodos virtuales ayudan a repartir mejor.

## Ensayo guiado
var anillo = new TreeSet<>(List.of(10,40,90)); // Posiciones de servidores
var nodo = anillo.ceiling(51); // El primer sucesor es 90
anillo.add(70); // La clave 51 pasa al 70

## Encargo
Encuentra el sucesor horario de la clave x en el anillo con nodos 20,60,80. Incluye el nodo exacto y vuelve al primero al pasar 80.

Abre curso/23/E14/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E14
python3 taller.py ejecutar E14 -- 55
python3 taller.py pista E14 --nivel 1
python3 taller.py verificar E14
~~~

## Entradas y salidas
- ['55'] → 60
- ['80'] → 80
- ['81'] → 20
- ['1'] → 20

## Comprueba tu razonamiento
Nodos en 10, 40 y 80. Al insertar 60, ¿qué clave cambia de dueño?

<details><summary>Explicación tras intentarlo</summary>

La búsqueda en un árbol ordenado devuelve el primer nodo mayor o igual. Al final del anillo se vuelve al inicio.

[Solución de referencia](solucion/Main.java)
</details>
