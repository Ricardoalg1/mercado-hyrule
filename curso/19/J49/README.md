# J49 · Pack y Dive
Astillero de Lurelin · Avanzada · 15 min · 10.36.49

Pack permite trabajar con buildpacks e inspeccionar metadatos. Dive desglosa capas y permite investigar espacio desperdiciado.

## Ensayo guiado
int base = 24, recursos = 6; // Dos capas de una imagen
int visibles = 25; // Otra capa oculta archivos
int retenidos = base + recursos - visibles; // Permanecen 5 MB en capas previas

## Encargo
Recibes tamaños en MB de capas inmutables y un último argumento de espacio visible. Calcula el espacio retenido que ya no se ve.

Abre curso/19/J49/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J49
python3 taller.py ejecutar J49 -- 10 3 10
python3 taller.py pista J49 --nivel 1
python3 taller.py verificar J49
~~~

## Entradas y salidas
- ['10', '3', '10'] → 3
- ['20', '20'] → 0
- ['9', '8', '2', '10'] → 9
- ['5', '0'] → 5

## Comprueba tu razonamiento
¿Con qué analizarías qué capa duplica bibliotecas?

<details><summary>Explicación tras intentarlo</summary>

Las capas inferiores siguen ocupando espacio. Resta el tamaño útil al total transferido.

[Solución de referencia](solucion/Main.java)
</details>
