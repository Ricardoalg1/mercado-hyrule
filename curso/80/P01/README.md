# P01 · Claves de la aldea
Archivo de Akkala · Avanzada · 26 min · 10.36.49

Una clave primaria identifica una fila. Una clave foránea impide almacenar ventas de una aldea inexistente. Usar H2 en modo PostgreSQL permite practicar relaciones en memoria. El dialecto y el plan de ejecución aún deben contrastarse en PostgreSQL.

## Ensayo guiado
CREATE TABLE mapa (id INT PRIMARY KEY);
INSERT INTO mapa VALUES (8);
La primera sentencia define la identidad y la segunda ocupa el ID 8.

## Encargo
Crea la tabla venta con columna pueblo que referencia aldea(id). Inserta x como pueblo. Imprime ok si existe y sin-aldea si falla la referencia.

Abre curso/80/P01/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar P01
python3 taller.py ejecutar P01 -- 1
python3 taller.py pista P01 --nivel 1
python3 taller.py verificar P01
~~~

## Entradas y salidas
- ['1'] → ok
- ['2'] → ok
- ['3'] → sin-aldea
- ['0'] → sin-aldea

## Comprueba tu razonamiento
¿Qué evita ventas huérfanas?

<details><summary>Explicación tras intentarlo</summary>

El motor comprueba que la fila referenciada exista al insertar. Captura exclusivamente la violación de integridad prevista.

[Solución de referencia](solucion/Main.java)
</details>
