# F57 · Un ensayo fiel
Prueba de la ciudadela · Intermedia · 15 min · 10.36.49

H2 acelera la práctica pero no garantiza la misma semántica de bloqueos o índices. Antes de producción usa el motor objetivo.

## Ensayo guiado
"V13__x".substring(1,3) // 13

## Encargo
Ordena nombres de migraciones PostgreSQL del tipo Vn__nombre.sql por versión numérica.

Abre curso/49/F57/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F57
python3 taller.py ejecutar F57 -- V2__b.sql V1__a.sql
python3 taller.py pista F57 --nivel 1
python3 taller.py verificar F57
~~~

## Entradas y salidas
- ['V2__b.sql', 'V1__a.sql'] → [V1__a.sql, V2__b.sql]
- ['V10__c.sql', 'V2__b.sql'] → [V2__b.sql, V10__c.sql]
- [] → []

## Comprueba tu razonamiento
Con Flyway, ¿qué haces para añadir otro índice si V2 ya se aplicó?

<details><summary>Explicación tras intentarlo</summary>

Separa el prefijo antes del doble guion bajo. Evita ordenar como texto. Las versiones ya ejecutadas deben seguir siendo reproducibles. Prueba la migración con una base temporal.

[Solución de referencia](solucion/Main.java)
</details>
