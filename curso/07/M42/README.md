# M42 · El primer día de mercado
Tarrey · Intermedia · 13 min · 10.36.49

El viaje termina con un alta real desde el navegador. El servidor vuelve a calcular el total con Pricing y la interfaz presenta el recibo. Los precios son de práctica y la cotización no descuenta stock.

## Ensayo guiado
cliente.post(2,4) // 8

## Encargo
Envía un alta al cliente de prueba. Rechaza ID 1 ya registrado. Para un alta nueva cotiza dos unidades al precio recibido.

Abre curso/07/M42/ejercicio/main.ts desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M42
python3 taller.py ejecutar M42 -- 73 30
python3 taller.py pista M42 --nivel 1
python3 taller.py verificar M42
~~~

## Entradas y salidas
- ['73', '30'] → 60
- ['1', '22'] → duplicado
- ['8', '6'] → 12

## Comprueba tu razonamiento
Elige el método de HttpClient que crea la ficha de un escudo.

<details><summary>Explicación tras intentarlo</summary>

Convierte los dos argumentos a número antes de invocar el adaptador. El alta crea una ficha. La segunda solicitud con el mismo ID permite comprobar la respuesta de conflicto.

[Solución de referencia](solucion/main.ts)
</details>
