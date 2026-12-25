# F52 · El centinela
Atalaya del mercado · Intermedia · 14 min · 10.36.49

Exponer una ruta en la configuración y autorizar a alguien a consultarla son decisiones distintas.

## Ensayo guiado
"ADMIN".equals("USER") // false

## Encargo
Autoriza health y permite consultar metrics solo a ADMIN. Cierra el resto.

Abre curso/48/F52/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F52
python3 taller.py ejecutar F52 -- health USER
python3 taller.py pista F52 --nivel 1
python3 taller.py verificar F52
~~~

## Entradas y salidas
- ['health', 'USER'] → true
- ['metrics', 'USER'] → false
- ['metrics', 'ADMIN'] → true
- ['env', 'ADMIN'] → false

## Comprueba tu razonamiento
¿Qué ruta permite una comprobación básica sin publicar métricas?

<details><summary>Explicación tras intentarlo</summary>

El acceso al diagnóstico distingue el rol de quien consulta. La comprobación no devuelve la lista de pedidos. La autorización de métricas se prueba aparte.

[Solución de referencia](solucion/Main.java)
</details>
