# J23 · Parámetros de la feria
Torre de Akkala · Intermedia · 17 min · 10.36.49

@Value sirve para inyectar un valor o expresión puntual. ConfigurationProperties agrupa opciones con conversión y validación en un objeto.

## Ensayo guiado
int pedidos = Math.min(130,2*50); // Llegan 130 y solo entran 100
int locales = pedidos * 20 / 100; // Se atienden 20 sin ir al almacén
int externas = pedidos - locales; // Otras 80 requieren lectura

## Encargo
Calcula atendidas con capacidad por puesto x, y puestos y demanda z. Hay 50 % de aciertos y hasta 120 lecturas por segundo.

Abre curso/13/J23/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J23
python3 taller.py ejecutar J23 -- 60 3 240
python3 taller.py pista J23 --nivel 1
python3 taller.py verificar J23
~~~

## Entradas y salidas
- ['60', '3', '240'] → 180
- ['0', '2', '8'] → 0
- ['100', '5', '500'] → 370
- ['60', '3', '23'] → 23

## Comprueba tu razonamiento
¿Qué clase reúne capacidad y límite de consultas?

<details><summary>Explicación tras intentarlo</summary>

Aplica primero el límite conjunto. La mitad entera entra por caché y el almacén atiende los fallos hasta su límite.

[Solución de referencia](solucion/Main.java)
</details>
