# M21 · La solicitud incompleta
Ciudadela · Intermedia · 19 min · 10.36.49

El formulario separa los datos recibidos de la ficha interna. Las restricciones del DTO se comprueban al cruzar la frontera de la API antes de ejecutar el alta.

## Ensayo guiado
record Cuenta(@Min(0) int saldo) {} // 0 válido, −1 falla

## Encargo
Valida que el precio sea positivo en el formulario antes de crear la ficha.

Abre curso/04/M21/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M21
python3 taller.py ejecutar M21 -- 0
python3 taller.py pista M21 --nivel 1
python3 taller.py verificar M21
~~~

## Entradas y salidas
- ['0'] → 400
- ['-1'] → 400
- ['1'] → 200
- ['30'] → 200

## Comprueba tu razonamiento
Activa Bean Validation al recibir el pedido de Kakariko.

<details><summary>Explicación tras intentarlo</summary>

La validación genera una colección de infracciones. Una colección vacía indica que pasó la regla. La validación comprueba las restricciones del formulario antes de permitir que el alta llegue al puesto.

[Solución de referencia](solucion/Main.java)
</details>
