# R01 · Una puerta para el bazar
La puerta de Kakariko · Avanzada · 14 min · 10.36.49

En la caravana hay diez servicios. Spring Cloud Gateway recibe las solicitudes del navegador y elige una ruta según la dirección y el método. El nombre mercado solo tiene sentido dentro de Docker.

## Ensayo guiado
GET /tienda/index.html // El navegador contacta con la puerta pública
GET /productos // La petición también pasa por la puerta y requiere autorización

## Encargo
Devuelve el destino del gateway para rutas bajo /tienda/ o /productos/. Solo se permiten estas dos familias. Usa mercado o 404.

Abre curso/34/R01/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar R01
python3 taller.py ejecutar R01 -- /tienda/index.html
python3 taller.py pista R01 --nivel 1
python3 taller.py verificar R01
~~~

## Entradas y salidas
- ['/tienda/index.html'] → mercado
- ['/productos/73'] → mercado
- ['/interno'] → 404
- ['/tiendas/a'] → 404

## Comprueba tu razonamiento
¿Qué servicio recibe primero la petición de la tienda?

<details><summary>Explicación tras intentarlo</summary>

El enrutamiento se hace sobre segmentos concretos. Delimita el prefijo con la barra para no confundir nombres similares.

[Solución de referencia](solucion/Main.java)
</details>
