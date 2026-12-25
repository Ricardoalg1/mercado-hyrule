# D02 · Arranque y disponibilidad
El puesto de Kakariko · Avanzada · 14 min · 10.36.49

Una dependencia iniciada todavía puede estar preparando sus índices. El servicio de rutas solo pasa su prueba de salud cuando calcula un trayecto desde el grafo.

## Ensayo guiado
docker compose ps // Localiza el componente que sigue arrancando
docker compose logs --tail 8 rutas // Revisa sus últimos mensajes sin detener los demás

## Encargo
Decide si todas las dependencias declaradas están healthy. Exige al menos una observación.

Abre curso/30/D02/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar D02
python3 taller.py ejecutar D02 -- healthy healthy
python3 taller.py pista D02 --nivel 1
python3 taller.py verificar D02
~~~

## Entradas y salidas
- ['healthy', 'healthy'] → true
- ['healthy', 'starting'] → false
- ['unhealthy'] → false
- [] → false

## Comprueba tu razonamiento
¿Qué espera el mercado antes de arrancar?

<details><summary>Explicación tras intentarlo</summary>

Un proceso en marcha puede seguir inicializando datos. Espera la señal de salud de cada dependencia necesaria.

[Solución de referencia](solucion/Main.java)
</details>
