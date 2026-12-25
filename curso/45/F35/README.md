# F35 · Dos viajeros a la vez
Archivo real · Intermedia · 22 min · 10.36.49

Dos transacciones pueden leer ausencia a la vez. La clave primaria protege la escritura y saveAndFlush anticipa restricciones.

## Ensayo guiado
if (ex.getSQLState().equals("23502")) throw ex; // campo obligatorio

## Encargo
Reproduce una clave duplicada en H2. Inserta cada ID y cuenta los conflictos SQL de unicidad.

Abre curso/45/F35/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F35
python3 taller.py ejecutar F35 -- 1 1
python3 taller.py pista F35 --nivel 1
python3 taller.py verificar F35
~~~

## Entradas y salidas
- ['1', '1'] → 1
- ['1', '2', '3'] → 0
- ['4', '4', '4'] → 2

## Comprueba tu razonamiento
¿Qué impide físicamente guardar dos filas con el mismo UUID?

<details><summary>Explicación tras intentarlo</summary>

SQLState 23505 indica duplicado. Propaga otros errores para evitar falsos positivos. Una consulta previa no elimina carreras. El laboratorio traduce el conflicto a 409 y permite volver a consultar.

[Solución de referencia](solucion/Main.java)
</details>
