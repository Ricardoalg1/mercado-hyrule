# M16 · El relevo del tendero
Hatelia · Intermedia · 16 min · 10.36.49

El puesto conoce el contrato del repositorio. La decisión de usar una colección o una base pertenece a la configuración externa. La dependencia del código apunta hacia el contrato.

## Ensayo guiado
record Caja(Lector entrada) {} // se acepta cualquier implementación de Lector

## Encargo
Haz que Puesto dependa de la interfaz y consulta el precio del artículo recibido.

Abre curso/03/M16/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M16
python3 taller.py ejecutar M16 -- arco
python3 taller.py pista M16 --nivel 1
python3 taller.py verificar M16
~~~

## Entradas y salidas
- ['arco'] → 40
- ['fruta'] → 8
- ['leche'] → 8

## Comprueba tu razonamiento
Inyecta el puerto en vez del adaptador de memoria.

<details><summary>Explicación tras intentarlo</summary>

Declara el parámetro con el tipo que ofrece la operación de lectura. El puesto conoce las operaciones del puerto. Cambiar de memoria a JPA solo exige conectar otro adaptador.

[Solución de referencia](solucion/Main.java)
</details>
