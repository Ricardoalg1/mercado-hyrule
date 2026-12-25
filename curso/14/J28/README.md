# J28 · JPA sobre MySQL
Biblioteca de Hyrule · Intermedia · 27 min · 10.36.49

El dialecto, los índices y el aislamiento importan. H2 facilita pruebas rápidas, pero el motor de destino decide los planes y bloqueos reales.

## Ensayo guiado
CREATE UNIQUE INDEX ux_sello ON permisos(sello) // Cada sello existente debe ser distinto
INSERT INTO permisos(sello) VALUES ('Z9') // Si Z9 ya existe, el motor rechaza la escritura

## Encargo
Crea un índice único de stock en el laboratorio H2. Inserta otra fila con stock y. Responde duplicado si SQLState es 23505 o creado.

Abre curso/14/J28/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J28
python3 taller.py ejecutar J28 -- 5 5
python3 taller.py pista J28 --nivel 1
python3 taller.py verificar J28
~~~

## Entradas y salidas
- ['5', '5'] → duplicado
- ['4', '8'] → creado
- ['0', '0'] → duplicado
- ['7', '5'] → creado

## Comprueba tu razonamiento
¿Qué prueba valida mejor una migración de MySQL?

<details><summary>Explicación tras intentarlo</summary>

El motor impone la restricción aunque dos clientes escriban. El código de error de H2 se debe contrastar con el motor final antes de migrar.

[Solución de referencia](solucion/Main.java)
</details>
