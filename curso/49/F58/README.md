# F58 · El taller automático
Prueba de la ciudadela · Intermedia · 14 min · 10.36.49

Ejecuta el ciclo Maven desde un entorno limpio con la misma versión de Java. Los fallos deben detener la publicación.

## Ensayo guiado
List.of("a","b").indexOf("b") // 1

## Encargo
En la lista de fases Maven determina si la fase recibida alcanza verify antes de permitir publicar.

Abre curso/49/F58/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F58
python3 taller.py ejecutar F58 -- package
python3 taller.py pista F58 --nivel 1
python3 taller.py verificar F58
~~~

## Entradas y salidas
- ['package'] → false
- ['verify'] → true
- ['deploy'] → true
- ['otra'] → false

## Comprueba tu razonamiento
¿Qué fase posterior a package ejecuta las verificaciones configuradas?

<details><summary>Explicación tras intentarlo</summary>

indexOf devuelve -1 si falta la fase. verify incluye las fases previas. Para pruebas separadas de integración hay que configurar el complemento correspondiente.

[Solución de referencia](solucion/Main.java)
</details>
