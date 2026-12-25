# J27 · Redis por operación
Biblioteca de Hyrule · Intermedia · 15 min · 10.36.49

Un repositorio Redis modela agregados por clave. StringRedisTemplate facilita operaciones concretas como contadores y expiración. Una caché debe poder reconstruirse.

## Ensayo guiado
int inicio = 122 / 60; // El evento cae en el minuto 2
boolean juntos = 179 / 60 == inicio; // true, último segundo de la ventana
boolean fuera = 180 / 60 != inicio; // true, empieza el minuto 3

## Encargo
Cuenta peticiones de un mismo puesto durante el minuto de la primera. Cada argumento expresa segundos desde la apertura.

Abre curso/14/J27/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J27
python3 taller.py ejecutar J27 -- 58 59 60
python3 taller.py pista J27 --nivel 1
python3 taller.py verificar J27
~~~

## Entradas y salidas
- ['58', '59', '60'] → 2
- ['60', '119', '120'] → 2
- ['0'] → 1
- ['10', '10', '11'] → 3

## Comprueba tu razonamiento
¿Qué usarías para incrementar un contador de consultas por puesto?

<details><summary>Explicación tras intentarlo</summary>

El cociente entero separa las ventanas de un minuto. En Redis se incorporaría a la clave y cada llegada ejecutaría INCR.

[Solución de referencia](solucion/Main.java)
</details>
