# E07 · Caché bajo demanda
Puestos de Kakariko · Avanzada · 15 min · 10.36.49

En cache-aside una lectura fallida consulta el origen y guarda la respuesta. La caducidad limita cuánto puede durar una copia antigua. El stock definitivo se verifica al reservar.

## Ensayo guiado
int visitas = 400, aciertos = 300; // Una tarde en la posada
int lecturas = visitas - aciertos; // Solo llegan 100 al origen
double tasa = (double) aciertos/visitas; // La caché sirve el 75 %

## Encargo
Calcula lecturas de origen para x solicitudes y acierto del y por ciento, truncando el número de aciertos.

Abre curso/22/E07/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E07
python3 taller.py ejecutar E07 -- 240 75
python3 taller.py pista E07 --nivel 1
python3 taller.py verificar E07
~~~

## Entradas y salidas
- ['240', '75'] → 60
- ['3', '50'] → 2
- ['7', '100'] → 0
- ['8', '0'] → 8

## Comprueba tu razonamiento
240 lecturas y 75 % de aciertos. ¿Cuántas llegan al origen si todos los puestos tienen capacidad?

<details><summary>Explicación tras intentarlo</summary>

Los fallos son el complemento del número entero de aciertos. Redondear ambos porcentajes perdería peticiones.

[Solución de referencia](solucion/Main.java)
</details>
