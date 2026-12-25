# F59 · El equipaje del viajero
Prueba de la ciudadela · Intermedia · 13 min · 10.36.49

Los secretos no se guardan en el repositorio ni se incorporan a la imagen. El ejercicio arranca en la interfaz local y borra H2 al salir.

## Ensayo guiado
"local".equals(perfil) // comprueba el entorno

## Encargo
Rechaza create-drop fuera del perfil local para proteger los datos persistentes.

Abre curso/49/F59/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F59
python3 taller.py ejecutar F59 -- local create-drop
python3 taller.py pista F59 --nivel 1
python3 taller.py verificar F59
~~~

## Entradas y salidas
- ['local', 'create-drop'] → true
- ['prod', 'create-drop'] → false
- ['prod', 'validate'] → true

## Comprueba tu razonamiento
¿Qué debe cambiar antes de usar datos persistentes reales?

<details><summary>Explicación tras intentarlo</summary>

Evita reconstruir el esquema de una base persistente al reiniciar. Separa configuración, pruebas, secretos y migraciones. Una copia restaurable debe preceder a cambios de datos.

[Solución de referencia](solucion/Main.java)
</details>
