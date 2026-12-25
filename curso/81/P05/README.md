# P05 · OpenAPI del bazar
Ciudadela · Avanzada · 17 min · 10.36.49

Un documento OpenAPI organiza las operaciones en paths. Cada ruta contiene métodos HTTP en minúsculas y cada operación declara respuestas por código. Las llaves identifican parámetros y el nombre del parámetro debe coincidir en la declaración.

## Ensayo guiado
/aldeas → get → responses → 200 representa una lista disponible.

## Encargo
Consulta el árbol de contrato dado. Recibes ruta y método en mayúsculas. Imprime el estado documentado o ausente.

Abre curso/81/P05/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar P05
python3 taller.py ejecutar P05 -- /productos GET
python3 taller.py pista P05 --nivel 1
python3 taller.py verificar P05
~~~

## Entradas y salidas
- ['/productos', 'GET'] → 200
- ['/productos', 'POST'] → 201
- ['/productos', 'DELETE'] → ausente
- ['/otra', 'GET'] → ausente

## Comprueba tu razonamiento
¿Dónde se documenta el resultado HTTP?

<details><summary>Explicación tras intentarlo</summary>

Resuelve primero la ruta, después normaliza el método. Sustituye claves ausentes con valores seguros.

[Solución de referencia](solucion/Main.java)
</details>
