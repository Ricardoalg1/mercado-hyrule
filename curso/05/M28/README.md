# M28 · La clave del almacén
Akkala · Intermedia · 17 min · 10.36.49

El primer parámetro de CrudRepository es la entidad. El segundo debe coincidir con el campo marcado como ID. En los genéricos usa la clase envolvente.

## Ensayo guiado
CrudRepository<Aldea, String> // clave de texto

## Encargo
Completa el repositorio con una clave Long. Imprime si la clave introducida coincide con el contrato.

Abre curso/05/M28/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M28
python3 taller.py ejecutar M28 -- Long
python3 taller.py pista M28 --nivel 1
python3 taller.py verificar M28
~~~

## Entradas y salidas
- ['Long'] → true
- ['Integer'] → false
- ['String'] → false

## Comprueba tu razonamiento
Completa el tipo del ID usado por Filas.

<details><summary>Explicación tras intentarlo</summary>

El segundo parámetro representa el tipo del identificador, usando su envoltorio. El segundo argumento del repositorio identifica el tipo de la clave primaria, no el precio ni las unidades.

[Solución de referencia](solucion/Main.java)
</details>
