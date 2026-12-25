# F18 · La bolsa y la cesta
Bolsa de Kakariko · Intermedia · 21 min · 10.36.49

Una compra utiliza una bolsa y un lote. Coordina objetos existentes en lugar de heredar de Wallet para definir una compra.

## Ensayo guiado
bolsa.pagar(8); // descuenta 8 si hay saldo

## Encargo
Compra un lote a 40 por unidad y muestra el saldo restante. Solo se reciben compras con fondos suficientes.

Abre curso/42/F18/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F18
python3 taller.py ejecutar F18 -- 100 2
python3 taller.py pista F18 --nivel 1
python3 taller.py verificar F18
~~~

## Entradas y salidas
- ['100', '2'] → 20
- ['40', '1'] → 0
- ['160', '3'] → 40

## Comprueba tu razonamiento
¿Qué saldo queda?

<details><summary>Explicación tras intentarlo</summary>

El lote conoce la cantidad y la bolsa controla el pago. La compra delega la validación del gasto en Wallet. Todavía falta separar la tarifa fija.

[Solución de referencia](solucion/Main.java)
</details>
