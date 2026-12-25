# La caravana de Hyrule

Continúa la feria de Java 21 y Spring Boot con un bazar Angular, dos servicios Spring independientes y tres almacenes. El inventario inicial incluye Leche Lon Lon y Manzana de Hatelia. La red de caminos es ficticia y solo sirve para practicar grafos. No representa el mapa de BOTW.

## Inicio en tu equipo

1. Abre Docker Desktop con Compose v2 reciente o posterior. Necesitas Python 3.10 o posterior y conexión para descargar las imágenes y dependencias en el primer arranque. Java, Maven y Node se ejecutan dentro de Docker. La prueba de referencia usó un Mac ARM y 4 GB asignados a Docker.
2. Descomprime todo el archivo. En una terminal situada dentro de la carpeta mercado-hyrule ejecuta `python3 iniciar.py`. En Windows puedes usar `py iniciar.py`. El asistente crea .env una sola vez, construye los servicios y espera a que los seis estén listos. Si necesitas otro puerto, configura PUERTO en .env antes de arrancar, por ejemplo PUERTO=18671.
3. Se abre [el bazar](http://127.0.0.1:8080/tienda/index.html) en el puerto elegido. Si lo cambiaste, usa el enlace impreso por el asistente. Entra con el valor de LAB_PASSWORD del archivo local .env. Puedes abrirlo con un editor. En Finder usa ⌘ + Mayús + punto para mostrar los archivos ocultos.
4. Abre MISIONES.md o la pestaña Docker de la academia. Si quieres ver directamente una prueba completa, ejecuta `python3 verificar.py`. Crea productos y recibos ficticios con identificadores propios y verifica el estado final. Ejecutarla de nuevo añade más ejemplos.
5. Para detener tu copia ejecuta `docker compose down`. Las ventas, el inventario y las rutas persisten en volúmenes. Conserva .env junto al proyecto. Perder sus claves puede impedir la reconexión a esos datos. No compartas el archivo ni uses contraseñas reales. Redis es temporal.

## Recorrido de una venta

El navegador entra únicamente por el puerto local del mercado. El catálogo, el pase temporal y la sesión de práctica son independientes de tu cuenta de la academia. El mercado consulta Redis y, si falta la ruta, pregunta al servicio rutas. Este busca el camino más corto en Neo4j. El inventario y el comprobante pendiente se escriben en H2 en una transacción. Un publicador envía el documento al servicio recibos, que lo inserta en MongoDB con un ID único. Leer recibo puede mostrar una espera breve. Repite la lectura para ver la copia de MongoDB.

- **Mercado**. Busca Caravana.java en src/main/java/dev/sinesas/hyrule. Aquí se implementan las consultas, el descuento, el bloqueo por producto y el reintento. El perfil caravana activa el flujo de Compose. Los ejercicios anteriores, incluida la feria, siguen en el mismo módulo.
- **Rutas**. Abre rutas/src/main/java/dev/sinesas/Rutas.java. Modifica las conexiones de práctica de una en una. La carga inicial usa MERGE. Retirar una fila de la lista de inicio no borra una relación existente.
- **Recibos**. Abre recibos/src/main/java/dev/sinesas/Recibos.java. El servicio se conecta con un usuario restringido a la base feria. El archivo explorar.py contiene la agregación por destino.
- **Interfaz**. El cliente está en bazar/src/app. Tras editar un módulo ejecuta otra vez `python3 iniciar.py` para reconstruirlo.

## Experimentos y diagnóstico

Ejecuta los pasos desde esta carpeta y en una copia de laboratorio. Añade python3 antes del nombre de cada script en MISIONES.md. Si usas Windows sustituye python3 por py.

| Acción | Resultado |
|---|---|
| `python3 explorar.py mapa` | Muestra los tramos de Neo4j. La consulta de ruta admite ambos sentidos. |
| `python3 explorar.py atajo` | Añade una relación de práctica entre Kakariko y Tarrey. |
| `python3 explorar.py restaurar` | Retira solo esa relación. |
| `python3 explorar.py cache` | Lee el valor de Tarrey y el TTL en Redis. |
| `python3 explorar.py invalidar` | Quita únicamente la copia temporal de Tarrey. |
| `python3 explorar.py ventas` | Lista cinco recibos recientes y agrupa por destino en MongoDB. |
| `python3 verificar.py --fallos` | Detiene y vuelve a iniciar recibos y Redis por separado en este proyecto de Compose. Espera la recuperación del comprobante y comprueba el acceso directo al grafo. |

Antes de la prueba automática restaura el recorrido inicial. Si interrumpes una prueba de fallos, vuelve a iniciar la copia. Puedes consultar el estado con `docker compose ps`. Los contenedores no necesitan puertos de bases de datos publicados. Los nombres de servicio funcionan en las redes internas. Esta es una tienda local de un solo viajero, sin pagos reales ni configuración para alojarla en internet. Las prácticas se marcan manualmente en la academia. Ni los pedidos ni las claves locales se envían a Supabase.

## Integrar cambios propios

El paquete parte de la solución de La feria de Hyrule. Mantén tus cambios anteriores en otra copia y compara pom.xml, Gate.java, las propiedades de la aplicación y bazar antes de integrarlos. Usa el paquete nuevo como base para conservar el empaquetado y los servicios. Si mantienes más de una copia a la vez, asigna un nombre de proyecto Compose y un puerto diferentes a cada una antes del primer inicio.
