# E20 · REST, RPC y GraphQL
Mensajeros de Hyrule · Avanzada · 16 min · 10.36.49

REST expone recursos, RPC modela llamadas y GraphQL permite pedir campos relacionados. Elegir una interfaz también implica limitar su coste.

## Ensayo guiado
GET /zonas/5 // Lectura REST de una zona
{ zona(id: 5) { nombre } } // Consulta GraphQL de un campo de la misma zona, si el esquema lo permite

## Encargo
Calcula el coste de una consulta anidada de x aldeas con y artículos por aldea. Cuenta cada aldea y cada artículo, y responde limite si superas z.

Abre curso/24/E20/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E20
python3 taller.py ejecutar E20 -- 3 4 15
python3 taller.py pista E20 --nivel 1
python3 taller.py verificar E20
~~~

## Entradas y salidas
- ['3', '4', '15'] → 15
- ['3', '4', '14'] → limite
- ['0', '9', '3'] → 0
- ['2', '0', '5'] → 2

## Comprueba tu razonamiento
El tablón necesita seleccionar campos de aldeas y artículos en una consulta flexible. ¿Qué contrato encaja?

<details><summary>Explicación tras intentarlo</summary>

Una única petición de red puede disparar muchas operaciones internas. Presupuesta también los resultados anidados.

[Solución de referencia](solucion/Main.java)
</details>
