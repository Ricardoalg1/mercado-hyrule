# F16 · Pagar la última rupia
Bolsa de Kakariko · Intermedia · 22 min · 10.36.49

Una operación fallida debe dejar la bolsa intacta. Valida el importe antes de restarlo.

## Ensayo guiado
if (edad < 0) throw new IllegalArgumentException();

## Encargo
Protege el saldo al descontar pagos. Prohíbe importes no positivos o mayores al saldo.

Abre curso/42/F16/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F16
python3 taller.py ejecutar F16 -- 5 3
python3 taller.py pista F16 --nivel 1
python3 taller.py verificar F16
~~~

## Entradas y salidas
- ['5', '3'] → 2
- ['5', '0'] → error
- ['5', '6'] → error
- ['5', '5'] → 0

## Comprueba tu razonamiento
Con 40 rupias, ¿qué gasto es válido?

<details><summary>Explicación tras intentarlo</summary>

Valida antes de cambiar el saldo. El rechazo preserva el estado previo. El límite superior es inclusivo. Pagar todo deja cero sin deuda.

[Solución de referencia](solucion/Main.java)
</details>
