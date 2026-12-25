# M26 · El maestro de llaves
Akkala · Intermedia · 19 min · 10.36.49

La anotación de propiedades describe cómo enlazar valores. La configuración registra explícitamente el tipo que el controlador Cartel recibirá por constructor.

## Ensayo guiado
var atributo = String.class.getAnnotation(Deprecated.class); // null si falta

## Encargo
Registra solo Ajustes en el arranque. Comprueba por nombre de clase qué se registró.

Abre curso/05/M26/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M26
python3 taller.py ejecutar M26 -- Ajustes
python3 taller.py pista M26 --nivel 1
python3 taller.py verificar M26
~~~

## Entradas y salidas
- ['Ajustes'] → true
- ['Inicio'] → false
- ['Otra'] → false

## Comprueba tu razonamiento
Registra Ajustes desde la configuración del bazar.

<details><summary>Explicación tras intentarlo</summary>

La anotación recibe el objeto Class del tipo de configuración. Spring registra el tipo de ajustes y puede entregarlo al componente que lo necesita.

[Solución de referencia](solucion/Main.java)
</details>
