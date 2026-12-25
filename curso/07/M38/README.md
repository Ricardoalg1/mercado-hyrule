# M38 · El espejo del inventario
Tarrey · Intermedia · 12 min · 10.36.49

Los datos JSON deben coincidir con la interfaz de Angular. Para esta tienda usa identificadores enteros que se representen con precisión en JavaScript. Para IDs muy grandes acuerda un formato de texto.

## Ensayo guiado
const n: number = Number("8"); // 8

## Encargo
Declara el identificador numérico y devuelve el ID siguiente.

Abre curso/07/M38/ejercicio/main.ts desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M38
python3 taller.py ejecutar M38 -- 73
python3 taller.py pista M38 --nivel 1
python3 taller.py verificar M38
~~~

## Entradas y salidas
- ['73'] → 74
- ['0'] → 1
- ['6'] → 7

## Comprueba tu razonamiento
Declara el tipo de los identificadores numéricos pequeños de la vitrina.

<details><summary>Explicación tras intentarlo</summary>

El tipo solo se comprueba al compilar con TypeScript. Number convierte el texto al ejecutar. TypeScript usa number para el ID de esta ficha. No convierte ni verifica automáticamente el JSON recibido.

[Solución de referencia](solucion/main.ts)
</details>
