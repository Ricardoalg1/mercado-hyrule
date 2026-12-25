# N05 · Depuración con trazas
Torre de la Meseta · Inicial · 16 min · 10.36.49

Una traza registra cómo cambia el estado al avanzar. En VS Code pulsa a la izquierda de la línea de la suma, inicia Debug y avanza con F10 para comparar el valor anterior y el nuevo.

## Ensayo guiado
int x=2;
x+=6; // x pasa a 8
x-=1; // x pasa a 7

## Encargo
Muestra la lista de saldos tras cada entrega. Revisa en el depurador el saldo de la segunda iteración.

Abre curso/60/N05/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N05
python3 taller.py ejecutar N05 -- 4 -2 5
python3 taller.py pista N05 --nivel 1
python3 taller.py verificar N05
~~~

## Entradas y salidas
- ['4', '-2', '5'] → [4, 2, 7]
- ['0'] → [0]
- [] → []

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['4', '-2', '5']?

<details><summary>Explicación tras intentarlo</summary>

Registra el valor dentro del bucle, después de sumar. Una traza registra cómo cambia el estado al avanzar. En VS Code pulsa a la izquierda de la línea de la suma, inicia Debug y avanza con F10 para comparar el valor anterior y el nuevo.

[Solución de referencia](solucion/Main.java)
</details>
