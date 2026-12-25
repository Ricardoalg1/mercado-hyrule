# J15 · La ficha del escudo
Mercado de la Ciudadela · Intermedia · 17 min · 10.36.49

REST modela recursos identificables y representaciones. Un DTO de entrada protege al dominio de campos controlados por el servidor.

## Ensayo guiado
int edad = 12; // Solicitud para el concurso
boolean entra = edad >= 10 && edad <= 15; // true, está entre los límites
int estado = entra ? 201 : 400; // Se admite la inscripción

## Encargo
Valida el precio x antes de aceptar una ficha. Imprime el estado HTTP 201 para precios de 1 a 1000000 y 400 fuera de rango.

Abre curso/11/J15/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J15
python3 taller.py ejecutar J15 -- 0
python3 taller.py pista J15 --nivel 1
python3 taller.py verificar J15
~~~

## Entradas y salidas
- ['0'] → 400
- ['1'] → 201
- ['1000001'] → 400
- ['1000000'] → 201

## Comprueba tu razonamiento
¿Dónde conviertes Formulario en Producto?

<details><summary>Explicación tras intentarlo</summary>

Los dos límites son inclusivos. Una ficha rechazada debe quedar fuera del repositorio.

[Solución de referencia](solucion/Main.java)
</details>
