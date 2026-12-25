# J46 · Permisos OAuth 2.0
Puertas de Gerudo · Avanzada · 22 min · 10.36.49

En un cliente público el flujo de código con PKCE vincula el intercambio al inicio de autorización. El servidor de recursos comprueba el token y los permisos requeridos.

## Ensayo guiado
var permisos = Set.of("SCOPE_mapa","SCOPE_lectura"); // Autoridades concedidas
boolean escribe = permisos.contains("SCOPE_edicion"); // false, falta el permiso de escritura

## Encargo
Convierte ámbitos de un JWT de aula en autoridades de Spring y comprueba SCOPE_bazar. Imprime 200 o 403.

Abre curso/18/J46/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J46
python3 taller.py ejecutar J46 -- bazar
python3 taller.py pista J46 --nivel 1
python3 taller.py verificar J46
~~~

## Entradas y salidas
- ['bazar'] → 200
- ['otro', 'bazar'] → 200
- ['bazar2'] → 403
- ['otro'] → 403

## Comprueba tu razonamiento
El pase es válido pero carece de bazar. ¿Qué estado esperas?

<details><summary>Explicación tras intentarlo</summary>

El conversor añade un prefijo al ámbito. Compara una autoridad entera y presupone que otra capa autenticó el pase.

[Solución de referencia](solucion/Main.java)
</details>
