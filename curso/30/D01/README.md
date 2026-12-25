# D01 · Diez piezas de la caravana
El puesto de Kakariko · Avanzada · 15 min · 10.36.49

El mercado sirve Angular y la API. Dos servicios Spring independientes calculan rutas y archivan recibos. Cada uno se conecta con su almacén por una red de Compose.

## Ensayo guiado
docker compose config --services // Lee los nombres sin imprimir la configuración secreta
docker compose ps --services --status running // Compara los servicios activos con los previstos

## Encargo
Construye la URL local del gateway usando el puerto x. Rechaza puertos fuera de 1 a 65535 con el mensaje invalido.

Abre curso/30/D01/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar D01
python3 taller.py ejecutar D01 -- 8080
python3 taller.py pista D01 --nivel 1
python3 taller.py verificar D01
~~~

## Entradas y salidas
- ['8080'] → http://127.0.0.1:8080/tienda/index.html
- ['18671'] → http://127.0.0.1:18671/tienda/index.html
- ['0'] → invalido
- ['65536'] → invalido

## Comprueba tu razonamiento
¿A qué dirección llegas desde el navegador del equipo?

<details><summary>Explicación tras intentarlo</summary>

El navegador usa la interfaz de bucle local. Los nombres internos de Compose solo tienen significado dentro de sus redes.

[Solución de referencia](solucion/Main.java)
</details>
