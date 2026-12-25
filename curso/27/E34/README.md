# E34 · Secretos y transporte
Guardia de la Ciudadela · Avanzada · 15 min · 10.36.49

TLS protege el tráfico entre extremos. Los secretos operativos requieren almacenamiento restringido, rotación y registros sin valores sensibles.

## Ensayo guiado
String clave = System.getenv("CLAVE_DEL_TALLER"); // Lee la variable durante el arranque
boolean lista = clave != null && !clave.isBlank(); // Verifica presencia sin registrar el secreto

## Encargo
Para un registro clave valor, sustituye los valores de token o clave por *** sin distinguir mayúsculas. Imprime clave=valor.

Abre curso/27/E34/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E34
python3 taller.py ejecutar E34 -- token demo
python3 taller.py pista E34 --nivel 1
python3 taller.py verificar E34
~~~

## Entradas y salidas
- ['token', 'demo'] → token=***
- ['Clave', 'muestra'] → Clave=***
- ['zona', 'K'] → zona=K
- ['TOKEN', 'a'] → TOKEN=***

## Comprueba tu razonamiento
¿Qué dejarías fuera de la imagen del bazar?

<details><summary>Explicación tras intentarlo</summary>

En este vocabulario cerrado, evita registrar dos campos sensibles. En producción usa una lista explícita de campos permitidos.

[Solución de referencia](solucion/Main.java)
</details>
