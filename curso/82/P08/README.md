# P08 · Formulario de cantidades
Tarrey · Avanzada · 12 min · 10.36.49

Un control de formulario recibe texto incluso si representa una cantidad. Convierte el texto a número y valida el tipo y el rango antes de enviar. Repite la validación en el servidor porque puede recibir otros clientes.

## Ensayo guiado
Number.isInteger(1.5) devuelve false aunque el valor sea finito.

## Encargo
Comprueba si la cantidad recibida es un entero de 1 a 10 inclusive. Muestra true o false.

Abre curso/82/P08/ejercicio/main.ts desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar P08
python3 taller.py ejecutar P08 -- 0
python3 taller.py pista P08 --nivel 1
python3 taller.py verificar P08
~~~

## Entradas y salidas
- ['0'] → false
- ['1'] → true
- ['2.5'] → false
- ['10'] → true
- ['11'] → false
- ['hola'] → false

## Comprueba tu razonamiento
¿Qué descarta cantidades fraccionarias?

<details><summary>Explicación tras intentarlo</summary>

Un rango por sí solo aceptaría valores con parte decimal. Verifica también que sea entero.

[Solución de referencia](solucion/main.ts)
</details>
