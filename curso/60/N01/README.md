# N01 · JDK, JVM y argumentos
Torre de la Meseta · Inicial · 13 min · 10.36.49

El JDK incluye javac, que transforma el fuente en bytecode, y java, que inicia la JVM. Al invocar main, la JVM entrega los argumentos como un arreglo de textos. El nombre de la clase queda fuera.

## Ensayo guiado
String[] viaje={"uno","dos","tres"};
System.out.println(viaje.length); // 3

## Encargo
Cuenta los paquetes que llegaron a la torre, uno por argumento.

Abre curso/60/N01/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N01
python3 taller.py ejecutar N01 -- sal pan
python3 taller.py pista N01 --nivel 1
python3 taller.py verificar N01
~~~

## Entradas y salidas
- ['sal', 'pan'] → 2
- [] → 0
- ['gema'] → 1

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['sal', 'pan']?

<details><summary>Explicación tras intentarlo</summary>

La longitud del arreglo es un campo y puede valer cero. El JDK incluye javac, que transforma el fuente en bytecode, y java, que inicia la JVM. Al invocar main, la JVM entrega los argumentos como un arreglo de textos. El nombre de la clase queda fuera.

[Solución de referencia](solucion/Main.java)
</details>
