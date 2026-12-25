# M02 · La marca de la botella
Kakariko · Inicial · 13 min · 10.36.49

El sello usa ocho bits. El patrón hexadecimal FF se interpreta como −1 en un byte con signo. Para leer su valor de 0 a 255 conserva el patrón y conviértelo a int.

## Ensayo guiado
Byte.toUnsignedInt((byte)-2) // 254

## Encargo
Interpreta la marca de un byte con signo en el intervalo 0 a 255.

Abre curso/01/M02/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M02
python3 taller.py ejecutar M02 -- -1
python3 taller.py pista M02 --nivel 1
python3 taller.py verificar M02
~~~

## Entradas y salidas
- ['-1'] → 255
- ['-128'] → 128
- ['0'] → 0
- ['3'] → 3

## Comprueba tu razonamiento
Convierte la marca del rancho a su valor sin signo.

<details><summary>Explicación tras intentarlo</summary>

Conserva los ocho bits. Los valores negativos cambian al sumarles 256. La misma secuencia de ocho bits da 255 al interpretarla sin signo. No hace falta modificar la botella original.

[Solución de referencia](solucion/Main.java)
</details>
