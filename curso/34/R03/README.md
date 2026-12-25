# R03 · El sello de la caravana
La puerta de Kakariko · Avanzada · 17 min · 10.36.49

Al reenviar una petición, cambiar el host puede hacer que el servidor interprete una compra desde su propia tienda como una solicitud de otro origen. La puerta conserva el host local y añade un sello a cada respuesta.

## Ensayo guiado
String sello = "entrada-7"; // El proxy etiqueta la respuesta
boolean paso = "entrada-7".equals(sello); // La marca ayuda a verificar el recorrido

## Encargo
Crea una cabecera X-Puesto con el primer argumento, solo para respuestas de tienda según y=1. Imprime el valor o ausente.

Abre curso/34/R03/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar R03
python3 taller.py ejecutar R03 -- Kakariko 1
python3 taller.py pista R03 --nivel 1
python3 taller.py verificar R03
~~~

## Entradas y salidas
- ['Kakariko', '1'] → Kakariko
- ['Tarrey', '0'] → ausente
- ['Hatelia', '1'] → Hatelia
- ['Kakariko', '0'] → ausente

## Comprueba tu razonamiento
¿Qué filtro conserva la dirección del navegador al reenviar?

<details><summary>Explicación tras intentarlo</summary>

El filtro se aplica únicamente a rutas seleccionadas. Una cabecera de diagnóstico no debe actuar como credencial.

[Solución de referencia](solucion/Main.java)
</details>
