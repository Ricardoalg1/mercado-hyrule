# F21 · El pacto de la tienda
Gremio de mercaderes · Intermedia · 14 min · 10.36.49

Toda implementación de Discount debe cumplir el contrato del cliente. Su resultado debe estar entre cero y el subtotal.

## Ensayo guiado
edad>=0 && edad<=120 // intervalo cerrado

## Encargo
Comprueba si un total descontado b respeta el intervalo de cero a subtotal a, inclusive.

Abre curso/43/F21/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F21
python3 taller.py ejecutar F21 -- 10 10
python3 taller.py pista F21 --nivel 1
python3 taller.py verificar F21
~~~

## Entradas y salidas
- ['10', '10'] → true
- ['10', '11'] → false
- ['10', '-1'] → false
- ['10', '0'] → true

## Comprueba tu razonamiento
¿Qué implementación viola el contrato con subtotal 80?

<details><summary>Explicación tras intentarlo</summary>

Toda estrategia intercambiable debe cumplir los dos extremos. Una rebaja que aumenta el precio rompe la garantía. También falla un total negativo.

[Solución de referencia](solucion/Main.java)
</details>
