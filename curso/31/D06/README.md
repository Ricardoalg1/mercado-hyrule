# D06 · Restaurar el grafo
Mensajeros de Hatelia · Avanzada · 15 min · 10.36.49

MERGE busca un patrón antes de crearlo. La clave única del nombre evita duplicar las aldeas. Los cambios del grafo sobreviven a reinicios en su volumen.

## Ensayo guiado
MATCH (a)-[r]->(b) // Sigue cada relación en una sola dirección
RETURN count(r) // Compara el total antes y después de retirar el atajo

## Encargo
Procesa MERGE y DELETE de un único atajo inicialmente ausente. Indica cuántas relaciones quedan al final.

Abre curso/31/D06/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar D06
python3 taller.py ejecutar D06 -- MERGE MERGE
python3 taller.py pista D06 --nivel 1
python3 taller.py verificar D06
~~~

## Entradas y salidas
- ['MERGE', 'MERGE'] → 1
- ['MERGE', 'DELETE'] → 0
- ['DELETE', 'DELETE'] → 0
- ['DELETE', 'MERGE'] → 1

## Comprueba tu razonamiento
¿Qué debe borrar la operación de restauración?

<details><summary>Explicación tras intentarlo</summary>

Representa el vínculo con una única bandera. Repetir MERGE con la misma identidad no incrementa una cuenta.

[Solución de referencia](solucion/Main.java)
</details>
