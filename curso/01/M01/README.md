# M01 · El sello del rancho
Kakariko · Inicial · 14 min · 10.36.49

La JVM mantiene el mismo rango para int y long en todas las plataformas. El ID de esta partida supera 2.147.483.647. Una L indica que el literal es de 64 bits.

## Ensayo guiado
long sello = 2_500_000_000L; // 2 500 millones

## Encargo
Declara el identificador de la leche como entero de 64 bits y suma el desplazamiento recibido. Quita la L, compila y restáurala.

Abre curso/01/M01/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M01
python3 taller.py ejecutar M01 -- 0
python3 taller.py pista M01 --nivel 1
python3 taller.py verificar M01
~~~

## Entradas y salidas
- ['0'] → 3000000001
- ['1'] → 3000000002
- ['-1'] → 3000000000

## Comprueba tu razonamiento
Elige el tipo primitivo de 64 bits para el ID de la leche.

<details><summary>Explicación tras intentarlo</summary>

El compilador lee primero el número y después intenta asignarlo. Los guiones bajos solo facilitan la lectura. El sufijo L permite escribir el identificador completo. Un int no podría guardar ese número.

[Solución de referencia](solucion/Main.java)
</details>
