# J13 · Initializr y compatibilidad
Laboratorio de Hatelia · Intermedia · 14 min · 10.36.49

Initializr crea una estructura a partir del lenguaje, gestor, versión y dependencias. La versión del JDK que ejecuta Maven puede diferir del IDE.

## Ensayo guiado
javac -version // Informa la versión del compilador de la terminal
mvn -version // Indica qué JDK selecciona Maven. Comprueba si ambos coinciden

## Encargo
Compara la versión del JDK y el release del proyecto. Imprime si el JDK es al menos tan reciente como el release.

Abre curso/10/J13/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J13
python3 taller.py ejecutar J13 -- 21.0.10 21
python3 taller.py pista J13 --nivel 1
python3 taller.py verificar J13
~~~

## Entradas y salidas
- ['21.0.10', '21'] → true
- ['17.0.1', '21'] → false
- ['25', '21'] → true
- ['21', '22'] → false

## Comprueba tu razonamiento
¿Qué dato compruebas si el compilador rechaza release 21?

<details><summary>Explicación tras intentarlo</summary>

Compara el primer componente numérico. Este filtro inicial detecta un JDK antiguo, aunque también hay que comprobar los releases admitidos por javac.

[Solución de referencia](solucion/Main.java)
</details>
