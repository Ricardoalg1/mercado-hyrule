# J01 · Recibos inmutables
Kakariko · Intermedia · 17 min · 10.36.49

Un record genera componentes finales y compara por valor. La inmutabilidad es superficial si un componente referencia una colección modificable.

## Ensayo guiado
var ruta = new ArrayList<>(List.of("Lago")); // Una parada
var diario = List.copyOf(ruta); // Toma una instantánea
ruta.clear(); // ruta queda vacía, diario conserva Lago

## Encargo
Guarda los nombres del carrito en un record, vacía el carrito original e imprime la lista del recibo.

Abre curso/08/J01/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J01
python3 taller.py ejecutar J01 -- leche escudo
python3 taller.py pista J01 --nivel 1
python3 taller.py verificar J01
~~~

## Entradas y salidas
- ['leche', 'escudo'] → [leche, escudo]
- ['pez'] → [pez]
- [] → []
- ['sal', 'sal'] → [sal, sal]

## Comprueba tu razonamiento
¿Cómo proteges la lista de artículos de un recibo frente a cambios del carrito?

<details><summary>Explicación tras intentarlo</summary>

Si ambas variables apuntan al mismo ArrayList, clear modifica también el recibo. Haz una copia defensiva antes de vaciar. Los String son inmutables.

[Solución de referencia](solucion/Main.java)
</details>
