# R02 · El pase del viajero
La puerta de Kakariko · Avanzada · 15 min · 10.36.49

El filtro de ruta añade X-Hyrule-Gateway a la respuesta. Una petición puede alcanzar el catálogo y carecer del pase que exige Spring Security. Un camino interno sin ruta en el gateway termina antes.

## Ensayo guiado
int estado = 401; // El servidor exige identificación
boolean renovar = estado == 401; // Solicita un pase válido antes de repetir la consulta

## Encargo
Decide el código esperado del gateway ante una petición GET a tienda o productos con pase válido (1) o ausente (0). La tienda es pública, los productos requieren pase y el resto devuelve 404.

Abre curso/34/R02/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar R02
python3 taller.py ejecutar R02 -- tienda 0
python3 taller.py pista R02 --nivel 1
python3 taller.py verificar R02
~~~

## Entradas y salidas
- ['tienda', '0'] → 200
- ['productos', '0'] → 401
- ['productos', '1'] → 200
- ['interno', '1'] → 404

## Comprueba tu razonamiento
¿Qué diferencia hay entre /productos sin pase y /listo?

<details><summary>Explicación tras intentarlo</summary>

Distingue el acceso a los archivos públicos de la autenticación de una solicitud protegida.

[Solución de referencia](solucion/Main.java)
</details>
