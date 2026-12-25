# E12 · Replicación
Archivo de la Ciudadela · Avanzada · 15 min · 10.36.49

Una réplica asíncrona puede tardar en ver el pedido recién creado. Una lectura inmediata podría mostrar un carrito anterior.

## Ensayo guiado
int confirmada = 42; // La escritura recibió la versión 42
int replica = 40; // La copia aún procesa la 40
boolean puedeLeer = replica >= confirmada; // false, se puede consultar al primario

## Encargo
Elige replica si su versión y alcanza la versión requerida x. En otro caso elige primario.

Abre curso/23/E12/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E12
python3 taller.py ejecutar E12 -- 7 6
python3 taller.py pista E12 --nivel 1
python3 taller.py verificar E12
~~~

## Entradas y salidas
- ['7', '6'] → primario
- ['7', '7'] → replica
- ['7', '8'] → replica
- ['0', '0'] → replica

## Comprueba tu razonamiento
¿Cómo dar lectura de la propia escritura tras pagar?

<details><summary>Explicación tras intentarlo</summary>

La versión de la última escritura del cliente marca un mínimo para la lectura.

[Solución de referencia](solucion/Main.java)
</details>
