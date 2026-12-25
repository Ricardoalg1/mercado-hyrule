# La caravana de Hyrule

Continúa la feria de Java 21 y Spring Boot con un bazar Angular, una puerta de entrada, tres servicios auxiliares, dos sistemas de mensajería y tres almacenes externos. El inventario inicial incluye Leche Lon Lon y Manzana de Hatelia. La red de caminos es ficticia y solo sirve para practicar grafos. No representa el mapa de BOTW.

## Elige cómo practicar

- **Mercado completo**. Sigue el inicio de abajo para ver funcionando las 24 prácticas y consultar la solución en Java.
- **Construcción guiada**. Desde una descarga limpia ejecuta `python3 forja.py` antes de modificar archivos. Se crea la carpeta vecina aprendiz-hyrule con claves nuevas, volúmenes independientes y puerto 18673. Abre allí MISIONES-RED.md y completa los cuatro TODO en orden. Ejecuta `python3 iniciar.py` dentro de esa carpeta después de cada cambio. Compara con los archivos originales cuando te atasques. Con poca memoria detén primero la otra copia con `docker compose stop` desde su propia carpeta.
- **Si actualizas el taller de seis servicios**, detén primero esa copia, conserva su .env privado en la carpeta de la versión completa y usa el mismo nombre de proyecto de Compose. Al iniciar se añade una contraseña local para RabbitMQ. El seguimiento se aplica a las compras nuevas. Evita ejecutar dos copias con el mismo proyecto.

## Inicio en tu equipo

1. Abre Docker Desktop con Compose v2 reciente o posterior. Necesitas Python 3.10 o posterior y conexión para descargar las imágenes y dependencias en el primer arranque. Java, Maven y Node se ejecutan dentro de Docker. La prueba de referencia usó un Mac ARM y 4 GB asignados a Docker.
2. Descomprime todo el archivo. En una terminal situada dentro de la carpeta mercado-hyrule ejecuta `python3 iniciar.py`. En Windows puedes usar `py iniciar.py`. El asistente crea .env una sola vez, construye los servicios y espera a que los diez estén listos. Si necesitas otro puerto, configura PUERTO en .env antes de arrancar, por ejemplo PUERTO=18671.
3. Se abre [el bazar](http://127.0.0.1:8080/tienda/index.html) en el puerto elegido. Si lo cambiaste, usa el enlace impreso por el asistente. Entra con el valor de LAB_PASSWORD del archivo local .env. Puedes abrirlo con un editor. En Finder usa ⌘ + Mayús + punto para mostrar los archivos ocultos.
4. Abre MISIONES.md y MISIONES-RED.md o la pestaña Docker de la academia. Si quieres ver directamente una prueba completa, ejecuta `python3 verificar.py`. Crea productos y recibos ficticios con identificadores propios y verifica el estado final. Ejecutarla de nuevo añade más ejemplos.
5. Para detener tu copia ejecuta `docker compose down`. Las ventas, el inventario y las rutas persisten en volúmenes. Conserva .env junto al proyecto. Perder sus claves puede impedir la reconexión a esos datos. No compartas el archivo ni uses contraseñas reales. Redis es temporal.

## Recorrido de una venta

El navegador entra únicamente por el puerto local de Spring Cloud Gateway. El catálogo, el pase temporal y la sesión de práctica son independientes de tu cuenta de la academia. El mercado consulta Redis y, si falta la ruta, pregunta al servicio rutas. Este busca el camino más corto en Neo4j. El inventario y el comprobante pendiente se escriben en H2 en una transacción. Un publicador envía el documento al servicio recibos, que lo inserta en MongoDB con un ID único. Leer recibo puede mostrar una espera breve. Repite la lectura para ver la copia de MongoDB.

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

## La red de mensajería

El gateway conserva el host local y deja que el mercado valide el pase. Cuando una consulta necesita datos de Neo4j, Resilience4j protege la llamada de mercado a rutas. Pulsa **Ver circuito** para ver el estado actual.

La tabla Salida se guarda junto al descuento. El publicador intenta enviar a ventas.v1. Despacho consume el evento y espera que RabbitMQ acepte y enrute la tarea antes de avanzar. El mercado consume caravana.preparar y bloquea la fila del pedido para registrar una sola preparación. **Seguir pedido** actualiza los datos bajo demanda. El offset aparece al preparar la orden. El recibo de MongoDB se entrega por separado.

Desde tu copia usa `python3 observar.py puerta`, `python3 observar.py tema`, `python3 observar.py grupo` y `python3 observar.py cola` para tomar medidas. Si cambiaste el mapa, ejecuta antes `python3 explorar.py restaurar`. Ejecuta `python3 verificar.py --fallos --red` para probar la entrega y repetir un evento real. La prueba añade ventas ficticias y pausa temporalmente recibos, Redis, despacho, RabbitMQ, Kafka y rutas, de uno en uno. No hagas compras simultáneas durante la prueba. Al interrumpirla vuelve a ejecutar iniciar.py.

Este laboratorio usa un solo nodo por tecnología. Kafka opera dentro de la red interna bus sin TLS ni autenticación. Una interrupción larga puede superar la retención del tema. Una tarea dañada puede bloquear el avance de su partición. Para producción harían falta autenticación entre servicios, cifrado, redundancia, supervisión y tratamiento de mensajes fallidos. Mantén el taller en tu equipo.
