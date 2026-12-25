# M39 · El mensajero del bazar
Tarrey · Intermedia · 13 min · 10.36.49

El servicio recibe el cliente de Angular mediante inyección. La vista delega las peticiones y se concentra en presentar estados, datos y errores.

## Ensayo guiado
const reloj = obtenerReloj(); // dependencia intercambiable

## Encargo
Inyecta el cliente del proveedor local de ensayo y consulta la ruta /productos/ID.

Abre curso/07/M39/ejercicio/main.ts desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M39
python3 taller.py ejecutar M39 -- 5
python3 taller.py pista M39 --nivel 1
python3 taller.py verificar M39
~~~

## Entradas y salidas
- ['5'] → GET /productos/5
- ['1'] → GET /productos/1
- ['9'] → GET /productos/9

## Comprueba tu razonamiento
Obtén la dependencia que envía las solicitudes de la tienda.

<details><summary>Explicación tras intentarlo</summary>

El proveedor entrega el objeto que resuelve get. En Angular lo proporciona el inyector. El servicio recibe el cliente HTTP configurado por Angular y aprovecha su cadena de interceptores.

[Solución de referencia](solucion/main.ts)
</details>
