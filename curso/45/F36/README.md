# F36 · El recibo exacto
Archivo real · Intermedia · 14 min · 10.36.49

Separa el contrato público del modelo persistente. No expongas automáticamente el comprador ni la versión interna.

## Ensayo guiado
record Vista(String nombre) {} // solo nombre

## Encargo
Genera un DTO de salida con el artículo y el total. Omite el comprador del segundo argumento.

Abre curso/45/F36/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F36
python3 taller.py ejecutar F36 -- arco Link 80
python3 taller.py pista F36 --nivel 1
python3 taller.py verificar F36
~~~

## Entradas y salidas
- ['arco', 'Link', '80'] → Recibo[item=arco, total=80]
- ['uva', 'Sidon', '4'] → Recibo[item=uva, total=4]
- ['pan', 'Zelda', '7'] → Recibo[item=pan, total=7]

## Comprueba tu razonamiento
¿Qué campo interno se debe omitir?

<details><summary>Explicación tras intentarlo</summary>

Selecciona explícitamente los campos públicos. Solo los campos de Receipt forman la respuesta y el propietario se valida antes de construirla.

[Solución de referencia](solucion/Main.java)
</details>
