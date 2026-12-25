# F01 · Rupias en la bolsa
La forja de Kakariko · Inicial · 14 min · 10.36.49

int guarda números enteros. Al usar += sumas al valor actual y guardas el resultado en la misma variable.

## Ensayo guiado
int n=7; n+=3; // ahora vale 10

## Encargo
Actualiza la bolsa inicial con la ganancia y descuenta cinco rupias.

Abre curso/40/F01/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F01
python3 taller.py ejecutar F01 -- 12 8
python3 taller.py pista F01 --nivel 1
python3 taller.py verificar F01
~~~

## Entradas y salidas
- ['12', '8'] → 15
- ['5', '0'] → 0
- ['8', '1'] → 4

## Comprueba tu razonamiento
¿Qué número imprime el mercader?

<details><summary>Explicación tras intentarlo</summary>

Suma la entrega antes de descontar el peaje. La bolsa guarda 20. La resta imprime 15 sin cambiar la bolsa.

[Solución de referencia](solucion/Main.java)
</details>
