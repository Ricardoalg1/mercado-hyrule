# J29 · Documentos de MongoDB
Biblioteca de Hyrule · Intermedia · 18 min · 10.36.49

Un pedido puede conservar una instantánea del nombre y precio de cada artículo. Las escrituras de un documento son atómicas. Una colección creciente sin límite exige otro diseño.

## Ensayo guiado
int tarifa = 7; // Valor al alquilar dos barcos
int pagado = 2 * tarifa; // Guarda 14 en el registro
tarifa = 9; // La tarifa actual cambia, el pago permanece en 14

## Encargo
Construye una instantánea de unidades x y tarifa y. El catálogo cambia después a z. Muestra el importe persistido.

Abre curso/14/J29/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J29
python3 taller.py ejecutar J29 -- 2 16 20
python3 taller.py pista J29 --nivel 1
python3 taller.py verificar J29
~~~

## Entradas y salidas
- ['2', '16', '20'] → 32
- ['3', '10', '1'] → 30
- ['0', '20', '99'] → 0
- ['5', '4', '8'] → 20

## Comprueba tu razonamiento
¿Qué conviene guardar dentro del recibo histórico?

<details><summary>Explicación tras intentarlo</summary>

El documento guarda los valores de la compra. Consultar el catálogo al leer un recibo antiguo lo revaloraría.

[Solución de referencia](solucion/Main.java)
</details>
