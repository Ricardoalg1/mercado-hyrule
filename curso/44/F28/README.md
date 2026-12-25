# F28 · Carga máxima
Mostrador de Hatelia · Intermedia · 19 min · 10.36.49

Un DTO puede declarar límites con Jakarta Validation. Activa su comprobación antes de ejecutar el controlador.

## Ensayo guiado
record Cuenta(@Min(0) int saldo) {} // 0 válido, −1 falla

## Encargo
Restringe la cantidad a entre una y diez unidades inclusive.

Abre curso/44/F28/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F28
python3 taller.py ejecutar F28 -- 0
python3 taller.py pista F28 --nivel 1
python3 taller.py verificar F28
~~~

## Entradas y salidas
- ['0'] → 400
- ['1'] → 200
- ['10'] → 200
- ['11'] → 400

## Comprueba tu razonamiento
Completa la anotación de validación sin @.

<details><summary>Explicación tras intentarlo</summary>

La validación genera una colección de infracciones. Una colección vacía indica que pasó la regla. Con el starter de validación, Spring rechaza el cuerpo inválido antes de llamar al servicio.

[Solución de referencia](solucion/Main.java)
</details>
