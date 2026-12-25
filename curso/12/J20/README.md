# J20 · La identidad de la fila
Archivo de Akkala · Intermedia · 25 min · 10.36.49

Una entidad tiene identidad persistente. JPA puede detectar cambios de una entidad gestionada y enviarlos al sincronizar la transacción.

## Ensayo guiado
c.setAutoCommit(false); // Inicia el trabajo sin confirmación inmediata
c.createStatement().executeUpdate("DELETE FROM cama"); // El cambio sigue pendiente
c.rollback(); // Recupera el contenido inicial

## Encargo
Cambia stock x a y dentro de una transacción JDBC. Deshazla y lee el stock de la base.

Abre curso/12/J20/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J20
python3 taller.py ejecutar J20 -- 8 3
python3 taller.py pista J20 --nivel 1
python3 taller.py verificar J20
~~~

## Entradas y salidas
- ['8', '3'] → 8
- ['0', '5'] → 0
- ['1', '0'] → 1
- ['4', '6'] → 4

## Comprueba tu razonamiento
¿Qué operación fuerza la sincronización SQL sin garantizar el commit?

<details><summary>Explicación tras intentarlo</summary>

Ejecutar SQL no implica confirmar una transacción. Desactiva el commit automático antes de actualizar y revierte antes de consultar.

[Solución de referencia](solucion/Main.java)
</details>
