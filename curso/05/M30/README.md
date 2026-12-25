# M30 · La guardia de la torre
Akkala · Intermedia · 13 min · 10.36.49

La lista de endpoints publicados y las reglas de autorización cumplen tareas diferentes. Health indica disponibilidad. Las métricas requieren el rol de administración del laboratorio.

## Ensayo guiado
Set.of("a","b").contains("b") // true

## Encargo
Configura la exposición para health y metrics, y comprueba si el nombre dado está incluido.

Abre curso/05/M30/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M30
python3 taller.py ejecutar M30 -- health
python3 taller.py pista M30 --nivel 1
python3 taller.py verificar M30
~~~

## Entradas y salidas
- ['health'] → true
- ['metrics'] → true
- ['env'] → false

## Comprueba tu razonamiento
Habilita únicamente el segundo endpoint que necesita la prueba de diagnóstico.

<details><summary>Explicación tras intentarlo</summary>

Publicar un endpoint y autorizar la consulta son dos decisiones independientes. Exponer una ruta de métricas no otorga permiso para verla. Comprueba el mismo recurso con dos roles.

[Solución de referencia](solucion/Main.java)
</details>
