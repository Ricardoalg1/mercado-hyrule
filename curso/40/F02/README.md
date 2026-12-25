# F02 · La puerta del santuario
La forja de Kakariko · Inicial · 14 min · 10.36.49

Un boolean solo puede ser true o false. Con && debes cumplir ambas condiciones. El operador >= incluye el límite.

## Ensayo guiado
4>=2 && true // true

## Encargo
Abre la puerta si tienes al menos tres corazones y la llave.

Abre curso/40/F02/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F02
python3 taller.py ejecutar F02 -- 3 true
python3 taller.py pista F02 --nivel 1
python3 taller.py verificar F02
~~~

## Entradas y salidas
- ['3', 'true'] → Open
- ['3', 'false'] → Locked
- ['2', 'true'] → Locked

## Comprueba tu razonamiento
¿Qué mensaje aparece?

<details><summary>Explicación tras intentarlo</summary>

Prueba el límite exacto con y sin llave. Tres corazones bastan y la llave está disponible. Con dos corazones verías Locked.

[Solución de referencia](solucion/Main.java)
</details>
