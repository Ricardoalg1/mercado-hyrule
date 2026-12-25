# F15 · Nacer sin deudas
Bolsa de Kakariko · Intermedia · 22 min · 10.36.49

Valida al construir para impedir que circule un objeto en estado imposible. Un saldo cero sí es válido.

## Ensayo guiado
if (edad < 0) throw new IllegalArgumentException();

## Encargo
Rechaza saldos iniciales negativos.

Abre curso/42/F15/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F15
python3 taller.py ejecutar F15 -- -1
python3 taller.py pista F15 --nivel 1
python3 taller.py verificar F15
~~~

## Entradas y salidas
- ['-1'] → error
- ['0'] → 0
- ['25'] → 25

## Comprueba tu razonamiento
¿Qué comparación rechaza únicamente los negativos?

<details><summary>Explicación tras intentarlo</summary>

Valida antes de cambiar el saldo. El rechazo preserva el estado previo. Con <= también rechazarías cero. El constructor protege la condición inicial.

[Solución de referencia](solucion/Main.java)
</details>
