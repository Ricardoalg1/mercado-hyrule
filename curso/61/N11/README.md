# N11 · Expresiones regulares
Bosque Kolog · Intermedia · 13 min · 10.36.49

Una expresión regular describe un patrón. Los corchetes indican un rango y las llaves la cantidad de repeticiones. String.matches exige que todo el texto cumpla la regla.

## Ensayo guiado
"A4".matches("[A-Z][0-9]") // true

## Encargo
Valida etiquetas con dos letras mayúsculas ASCII, guion y tres dígitos.

Abre curso/61/N11/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N11
python3 taller.py ejecutar N11 -- KO-001
python3 taller.py pista N11 --nivel 1
python3 taller.py verificar N11
~~~

## Entradas y salidas
- ['KO-001'] → true
- ['ko-001'] → false
- ['KO-01'] → false
- ['KO-1300'] → false

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['KO-001']?

<details><summary>Explicación tras intentarlo</summary>

Cada bloque tiene su propia cantidad de repeticiones. Una expresión regular describe un patrón. Los corchetes indican un rango y las llaves la cantidad de repeticiones. String.matches exige que todo el texto cumpla la regla.

[Solución de referencia](solucion/Main.java)
</details>
