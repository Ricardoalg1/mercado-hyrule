# E29 · Descubrimiento
Red de aldeas · Avanzada · 15 min · 10.36.49

Las réplicas cambian de dirección. Un nombre de servicio estable y un mecanismo de descubrimiento permiten localizar instancias disponibles.

## Ensayo guiado
var disponibles = new HashSet<>(Set.of("a","b")); // Réplicas saludables
disponibles.remove("a"); // El control de disponibilidad falló
boolean candidata = disponibles.contains("b"); // true, b sigue atendiendo

## Encargo
Filtra las instancias con estado lista y devuelve sus nombres en orden de descubrimiento. Entrada nombre:estado.

Abre curso/26/E29/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E29
python3 taller.py ejecutar E29 -- A:lista B:caida
python3 taller.py pista E29 --nivel 1
python3 taller.py verificar E29
~~~

## Entradas y salidas
- ['A:lista', 'B:caida'] → [A]
- ['B:caida'] → []
- ['C:lista', 'A:lista'] → [C, A]
- [] → []

## Comprueba tu razonamiento
¿Qué debe dejar de recibir tráfico tras fallar readiness?

<details><summary>Explicación tras intentarlo</summary>

La dirección de una instancia cambia. Solo las entradas preparadas participan en el reparto.

[Solución de referencia](solucion/Main.java)
</details>
