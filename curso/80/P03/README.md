# P03 · Migración del inventario
Archivo de Akkala · Avanzada · 24 min · 10.36.49

Una migración transforma el esquema existente de forma controlada. Al introducir una columna obligatoria en una tabla poblada hay que decidir qué valor recibirán las filas anteriores y si puede repetirse la operación.

## Ensayo guiado
ALTER TABLE puesto ADD COLUMN region VARCHAR DEFAULT 'K';
El código previo puede seguir insertando filas sin especificar región.

## Encargo
Añade la columna stock INT NOT NULL con valor predeterminado x. Ejecuta la misma migración dos veces con IF NOT EXISTS y lee el stock del artículo existente.

Abre curso/80/P03/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar P03
python3 taller.py ejecutar P03 -- 0
python3 taller.py pista P03 --nivel 1
python3 taller.py verificar P03
~~~

## Entradas y salidas
- ['0'] → 0
- ['9'] → 9
- ['18'] → 18
- ['3'] → 3

## Comprueba tu razonamiento
¿Cómo aportas un valor inicial a las filas existentes?

<details><summary>Explicación tras intentarlo</summary>

Diseña una evolución compatible con los registros previos. La segunda aplicación debe reconocer la columna existente.

[Solución de referencia](solucion/Main.java)
</details>
