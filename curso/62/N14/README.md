# N14 · Recursividad en la torre
Santuario de Lanayru · Intermedia · 14 min · 10.36.49

Una llamada recursiva resuelve un problema menor. El caso base evita una cadena infinita. Aquí se consumen tiempo y pila O(n). Para alturas grandes prefiere una iteración.

## Ensayo guiado
subir(3) → 3 + subir(2) → 3 + 2 + 1 + 0

## Encargo
Suma recursivamente los costes 1 a n de subir los pisos. Recibe de 0 a 100.

Abre curso/62/N14/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N14
python3 taller.py ejecutar N14 -- 4
python3 taller.py pista N14 --nivel 1
python3 taller.py verificar N14
~~~

## Entradas y salidas
- ['4'] → 10
- ['0'] → 0
- ['1'] → 1
- ['6'] → 21

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['4']?

<details><summary>Explicación tras intentarlo</summary>

El coste del último piso se agrega al acumulado de los anteriores. Una llamada recursiva resuelve un problema menor. El caso base evita una cadena infinita. Aquí se consumen tiempo y pila O(n). Para alturas grandes prefiere una iteración.

[Solución de referencia](solucion/Main.java)
</details>
