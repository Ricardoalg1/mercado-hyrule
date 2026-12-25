# F44 · El centro del reino
Observatorio de Akkala · Intermedia · 18 min · 10.36.49

Con un único equipo y una base, empieza con límites internos claros. Una separación de procesos también introduce fallos de red.

## Ensayo guiado
var total=Precios.total(3,4); // 12

## Encargo
Orquesta una compra desde Checkout. Obtén el subtotal de Precios y guárdalo en Pedidos.

Abre curso/47/F44/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F44
python3 taller.py ejecutar F44 -- 5 2
python3 taller.py pista F44 --nivel 1
python3 taller.py verificar F44
~~~

## Entradas y salidas
- ['5', '2'] → pedido-10
- ['10', '0'] → pedido-0
- ['7', '3'] → pedido-21

## Comprueba tu razonamiento
¿Qué pieza debe poder probarse sin HTTP ni JPA?

<details><summary>Explicación tras intentarlo</summary>

El orquestador enlaza casos de uso sin duplicar las reglas de precio. La regla de precio es independiente. Un módulo propio deja abierta una extracción posterior si se justifica.

[Solución de referencia](solucion/Main.java)
</details>
