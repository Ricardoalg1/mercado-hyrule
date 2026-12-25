# F38 · Una llave por viajero
Guardia de la ciudadela · Intermedia · 13 min · 10.36.49

El laboratorio local crea traveler únicamente si se configura LAB_PASSWORD. Para el ejercicio usa una clave exclusiva y el codificador de Spring.

## Ensayo guiado
"  ".isBlank() // true

## Encargo
Admite la creación de un usuario de ensayo si llega una clave no vacía. Usa solo nombres ficticios.

Abre curso/46/F38/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F38
python3 taller.py ejecutar F38 -- 
python3 taller.py pista F38 --nivel 1
python3 taller.py verificar F38
~~~

## Entradas y salidas
- [] → false
- ['luna'] → true
- ['sol'] → true

## Comprueba tu razonamiento
Sin variable ni usuario de prueba, ¿quién puede iniciar sesión en el laboratorio?

<details><summary>Explicación tras intentarlo</summary>

Comprueba primero la existencia del dato para que && evite acceder al índice inexistente. El almacén de usuarios arranca vacío. HTTP Basic se limita aquí a la práctica local.

[Solución de referencia](solucion/Main.java)
</details>
