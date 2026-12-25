# F11 · Archivo de reliquias
El laboratorio de Hatelia · Intermedia · 16 min · 10.36.49

Con Spring Data JPA y una base configurada, un repositorio ofrece búsquedas por identificador. Aquí Relic es una entidad cuya clave @Id es de tipo Long.

## Ensayo guiado
Optional.empty().orElse("nada") // nada

## Encargo
Consulta findById del repositorio simulado. Solo existe la reliquia 7. Devuelve ausente si falta.

Abre curso/41/F11/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F11
python3 taller.py ejecutar F11 -- 7
python3 taller.py pista F11 --nivel 1
python3 taller.py verificar F11
~~~

## Entradas y salidas
- ['7'] → Trifuerza
- ['6'] → ausente
- ['0'] → ausente

## Comprueba tu razonamiento
Escribe el método que busca la reliquia por su identificador.

<details><summary>Explicación tras intentarlo</summary>

La consulta devuelve Optional para representar la ausencia. findById devuelve un Optional. Puede estar vacío si aún no se ha registrado la reliquia.

[Solución de referencia](solucion/Main.java)
</details>
