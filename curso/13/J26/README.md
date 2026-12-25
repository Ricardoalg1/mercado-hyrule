# J26 · Logs durante el festival
Torre de Akkala · Intermedia · 15 min · 10.36.49

El endpoint loggers permite cambiar temporalmente el nivel de un paquete si se habilita y autoriza. Los logs detallados cuestan recursos y pueden contener datos privados.

## Ensayo guiado
int segundos = 75; // Duración de la investigación
String nivel = segundos < 60 ? "TRACE" : "INFO"; // Concluyó el minuto de detalle, vuelve a INFO

## Encargo
Para el paquete dev.hyrule y sus hijos habilita DEBUG durante los primeros 300 segundos. En cualquier otro caso usa INFO. Recibes segundos y paquete.

Abre curso/13/J26/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J26
python3 taller.py ejecutar J26 -- 0 dev.hyrule
python3 taller.py pista J26 --nivel 1
python3 taller.py verificar J26
~~~

## Entradas y salidas
- ['0', 'dev.hyrule'] → DEBUG
- ['300', 'dev.hyrule'] → INFO
- ['299', 'dev.hyrule.api'] → DEBUG
- ['8', 'org.datos'] → INFO

## Comprueba tu razonamiento
¿Qué cambio limita mejor el ruido?

<details><summary>Explicación tras intentarlo</summary>

Aplica simultáneamente el intervalo temporal y el filtro de paquete. Evita registrar claves y cuerpos de autenticación.

[Solución de referencia](solucion/Main.java)
</details>
