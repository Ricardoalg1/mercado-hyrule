# F39 · El sello de origen
Guardia de la ciudadela · Intermedia · 14 min · 10.36.49

Cuando el navegador adjunta credenciales, protege los cambios de estado. Una petición válida debe enviar el token de su sesión.

## Ensayo guiado
"uno".equals("dos") // false

## Encargo
Simula la política para GET y POST de sesión. El POST exige que el token recibido coincida con el esperado.

Abre curso/46/F39/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F39
python3 taller.py ejecutar F39 -- GET
python3 taller.py pista F39 --nivel 1
python3 taller.py verificar F39
~~~

## Entradas y salidas
- ['GET'] → true
- ['POST', 'a', 'a'] → true
- ['POST', 'a', 'b'] → false
- ['POST'] → false

## Comprueba tu razonamiento
Con la protección activa y sin token, ¿qué estado se espera?

<details><summary>Explicación tras intentarlo</summary>

La sesión por sí sola no demuestra que el formulario venga del cliente legítimo. La identidad por sí sola no cubre CSRF. En MockMvc añade with(csrf()) a los casos válidos.

[Solución de referencia](solucion/Main.java)
</details>
