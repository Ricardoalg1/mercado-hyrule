# J02 · Resultados sellados
Kakariko · Intermedia · 20 min · 10.36.49

Una interfaz sealed restringe las implementaciones. Un switch con patrones cubre cada resultado posible de reservar un escudo.

## Ensayo guiado
enum Luz { ROJA, VERDE } // Dos estados posibles
var luz = Luz.ROJA; // El guardia cierra el paso
int paso = switch(luz){case ROJA -> 0; case VERDE -> 1;}; // Queda 0 y cada estado tiene una rama

## Encargo
Devuelve las unidades de la venta o cero si la operación se canceló. Usa switch exhaustivo sin default.

Abre curso/08/J02/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J02
python3 taller.py ejecutar J02 -- 3 si
python3 taller.py pista J02 --nivel 1
python3 taller.py verificar J02
~~~

## Entradas y salidas
- ['3', 'si'] → 3
- ['8', 'no'] → 0
- ['2', 'si'] → 2
- ['1', 'no'] → 0

## Comprueba tu razonamiento
Añades un resultado Cancelado. ¿Qué detectará el switch exhaustivo de FeriaTest sin default?

<details><summary>Explicación tras intentarlo</summary>

El compilador enumera las implementaciones permitidas y comprueba que cada resultado tenga una rama.

[Solución de referencia](solucion/Main.java)
</details>
