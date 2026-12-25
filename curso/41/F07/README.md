# F07 · Activa el laboratorio
El laboratorio de Hatelia · Intermedia · 18 min · 10.36.49

Crea un proyecto Java con Spring Web en Spring Initializr. La anotación de la clase principal activa la configuración automática y la búsqueda de componentes en su paquete y subpaquetes.

## Ensayo guiado
var atributo = String.class.getAnnotation(Deprecated.class); // null si falta

## Encargo
Marca el inicio de la aplicación para activar la autoconfiguración. Inspecciona la clase indicada.

Abre curso/41/F07/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F07
python3 taller.py ejecutar F07 -- Inicio
python3 taller.py pista F07 --nivel 1
python3 taller.py verificar F07
~~~

## Entradas y salidas
- ['Inicio'] → true
- ['Tienda'] → false
- ['Otra'] → false

## Comprueba tu razonamiento
¿Qué anotación completa el arranque?

<details><summary>Explicación tras intentarlo</summary>

El escaneo parte del paquete de la clase anotada. @SpringBootApplication reúne la configuración, la configuración automática y el escaneo de componentes.

[Solución de referencia](solucion/Main.java)
</details>
