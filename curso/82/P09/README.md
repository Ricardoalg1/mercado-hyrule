# P09 · Estado inmutable del carrito
Tarrey · Avanzada · 13 min · 10.36.49

Un reductor recibe estado y acción y devuelve la siguiente versión del estado. Mantener el valor anterior permite reproducir acciones y evita modificar referencias compartidas en componentes Angular.

## Ensayo guiado
const otra = [...lista, "arco"];
El contenido previo sigue disponible para deshacer.

## Encargo
Calcula el saldo final de un carrito que empieza vacío. Cada argumento suma o resta unidades. El saldo se limita a cero tras cada acción.

Abre curso/82/P09/ejercicio/main.ts desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar P09
python3 taller.py ejecutar P09 -- 1 -3 2
python3 taller.py pista P09 --nivel 1
python3 taller.py verificar P09
~~~

## Entradas y salidas
- ['1', '-3', '2'] → 2
- [] → 0
- ['2', '4', '-1'] → 5
- ['-1'] → 0

## Comprueba tu razonamiento
¿Cómo se crea una copia superficial de una lista?

<details><summary>Explicación tras intentarlo</summary>

La restricción se aplica en cada transición. Si solo se aplicara al final, una retirada inválida descontaría compras futuras.

[Solución de referencia](solucion/main.ts)
</details>
