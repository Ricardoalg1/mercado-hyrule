# M34 · El destinatario del sello
Desierto Gerudo · Intermedia · 16 min · 10.36.49

El emisor especifica quién creó el token. La audiencia identifica al servicio destinatario. El decodificador del bazar valida ambos campos y el tiempo de vida.

## Ensayo guiado
List.of("torre").contains("torre") // true

## Encargo
Después de validar la firma, comprueba que la lista de destinatarios del JWT incluya mercado. Usa solo datos de práctica.

Abre curso/06/M34/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M34
python3 taller.py ejecutar M34 -- mercado
python3 taller.py pista M34 --nivel 1
python3 taller.py verificar M34
~~~

## Entradas y salidas
- ['mercado'] → true
- ['otra'] → false
- ['torre', 'mercado'] → true

## Comprueba tu razonamiento
Escribe el nombre que espera el validador de audiencia.

<details><summary>Explicación tras intentarlo</summary>

La audiencia identifica quién puede consumir el token. Construir un JWT de ensayo no valida su firma. La audiencia identifica al destinatario. Una firma válida para otro servicio sigue siendo insuficiente.

[Solución de referencia](solucion/Main.java)
</details>
