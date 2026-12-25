# J41 · Recorte de persistencia
Sala de desafíos · Avanzada · 25 min · 10.36.49

DataJpaTest prepara entidades y repositorios. La reversión habitual puede esconder errores que solo aparecen al sincronizar SQL.

## Ensayo guiado
INSERT INTO llave(id) VALUES (8) // Inserta una clave primaria nueva
INSERT INTO llave(id) VALUES (8) // El segundo intento entra en conflicto y deja una sola llave

## Encargo
Inserta un segundo puesto de ID y en H2 y muestra 409 si se duplicó la clave primaria o 201 al crearlo.

Abre curso/17/J41/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J41
python3 taller.py ejecutar J41 -- 3 73
python3 taller.py pista J41 --nivel 1
python3 taller.py verificar J41
~~~

## Entradas y salidas
- ['3', '73'] → 409
- ['3', '74'] → 201
- ['1', '1'] → 201
- ['0', '73'] → 409

## Comprueba tu razonamiento
¿Cómo detectas una restricción antes de finalizar la prueba?

<details><summary>Explicación tras intentarlo</summary>

La clave se valida al ejecutar la sentencia. En JPA puede diferirse hasta flush. Propaga errores ajenos a la duplicidad.

[Solución de referencia](solucion/Main.java)
</details>
