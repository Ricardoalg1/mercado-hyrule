# F19 · Separar el mostrador
Gremio de mercaderes · Intermedia · 16 min · 10.36.49

Una tarifa puede cambiar por economía del juego y una cuenta por reglas de saldo. Separa esos motivos de cambio.

## Ensayo guiado
var recibo=Facturas.emitir(venta); // delegación

## Encargo
Delega la cotización de precio por unidades al servicio de precios.

Abre curso/43/F19/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F19
python3 taller.py ejecutar F19 -- 20 2
python3 taller.py pista F19 --nivel 1
python3 taller.py verificar F19
~~~

## Entradas y salidas
- ['20', '2'] → 40
- ['7', '3'] → 21
- ['1', '8'] → 8

## Comprueba tu razonamiento
¿Dónde cambiarías el cálculo de una rebaja?

<details><summary>Explicación tras intentarlo</summary>

Evita duplicar la regla en la consola. Pricing calcula importes. La bolsa protege el saldo y el controlador adapta HTTP.

[Solución de referencia](solucion/Main.java)
</details>
