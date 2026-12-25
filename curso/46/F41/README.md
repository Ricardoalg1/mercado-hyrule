# F41 · La sala del consejo
Guardia de la ciudadela · Intermedia · 13 min · 10.36.49

Las métricas pueden revelar detalles operativos. Restringe su consulta a administradores.

## Ensayo guiado
List.of("ROLE_USER").contains("USER") // false

## Encargo
Comprueba la autoridad de administrador entre las recibidas.

Abre curso/46/F41/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F41
python3 taller.py ejecutar F41 -- ADMIN
python3 taller.py pista F41 --nivel 1
python3 taller.py verificar F41
~~~

## Entradas y salidas
- ['ADMIN'] → false
- ['ROLE_ADMIN'] → true
- ['ROLE_USER', 'ROLE_ADMIN'] → true
- [] → false

## Comprueba tu razonamiento
¿Qué autoridad busca hasRole con el prefijo predeterminado?

<details><summary>Explicación tras intentarlo</summary>

hasRole añade el prefijo antes de buscar la autoridad. La prueba con roles("ADMIN") crea la autoridad adecuada. El usuario del laboratorio carece de ese permiso.

[Solución de referencia](solucion/Main.java)
</details>
