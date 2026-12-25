# Caravana · Doce prácticas con Docker Compose

Comienza por LEEME.md. En cada práctica comprueba la respuesta en la tienda o en los datos locales.

## 1 · Microservicios con Compose · El puesto de Kakariko

[Referencia](https://docs.docker.com/compose/how-tos/startup-order/)

### D01 · Diez piezas de la caravana

El mercado sirve Angular y la API. Dos servicios Spring independientes calculan rutas y archivan recibos. Cada uno se conecta con su almacén por una red de Compose.

**Práctica**. Descarga la caravana, abre LEEME.md y ejecuta iniciar.py. Comprueba los diez servicios con Docker Desktop. Entra en la tienda con la clave local de práctica.

¿A qué dirección llegas desde el navegador del equipo?

<details><summary>Comprobar</summary>

La tienda local. Compose publica el gateway en la interfaz local. La aplicación resuelve los demás servicios por sus nombres internos.

</details>

### D02 · Arranque y disponibilidad

Una dependencia iniciada todavía puede estar preparando sus índices. El servicio de rutas solo pasa su prueba de salud cuando calcula un trayecto desde el grafo.

**Práctica**. Abre compose.yaml y localiza la comprobación de rutas. Examina los registros de arranque de rutas y mercado. Comprueba el trayecto a Tarrey desde la tienda.

¿Qué espera el mercado antes de arrancar?

<details><summary>Comprobar</summary>

La salud de sus dependencias. Las comprobaciones de salud validan la disponibilidad inicial. Después del arranque también se necesitan tiempos límite y recuperación.

</details>

### D03 · Un pedido de prueba

La contraseña de laboratorio permite obtener un pase temporal. Angular lo mantiene en memoria y lo envía a las rutas del catálogo. Los servicios internos reciben solo datos de la operación.

**Práctica**. Registra un elixir a 16 rupias con tres unidades y un ID libre. Compra una para Tarrey. Verifica que quedan dos y anota el identificador del pedido.

¿Dónde se descuenta el stock de la tienda?

<details><summary>Comprobar</summary>

En la transacción del mercado. El mercado conserva el inventario de la feria en H2 con un volumen local. El documento de MongoDB es una copia histórica.

</details>

## 2 · Neo4j y caminos · Mensajeros de Hatelia

[Referencia](https://neo4j.com/docs/cypher-manual/current/patterns/shortest-paths/)

### D04 · Paradas y relaciones

En el grafo de práctica hay cinco paradas y caminos con coste uniforme. La consulta puede recorrer los caminos en ambos sentidos. Es una red inventada para el laboratorio.

**Práctica**. Ejecuta explorar.py mapa y localiza cada tramo. Consulta Tarrey y compara el resultado con la lista de paradas del navegador.

¿Cuántas relaciones unen Kakariko y Tarrey pasando por Hatelia?

<details><summary>Comprobar</summary>

Dos. El recorrido tiene tres nodos y dos tramos. El controlador devuelve los nombres ordenados.

</details>

### D05 · Un atajo de prueba

La ruta se calcula con shortestPath. Un nuevo camino directo cambia el recorrido mínimo del grafo, aunque el mercado todavía podría recordar la ruta anterior.

**Práctica**. Ejecuta explorar.py atajo y después explorar.py invalidar. Consulta Tarrey. Deben aparecer solo el origen y el destino. Comprueba el mapa y conserva el atajo para la siguiente misión.

¿Qué relación reduce el recorrido a un solo tramo?

<details><summary>Comprobar</summary>

Kakariko y Tarrey. La relación temporal lleva una marca para poder retirarla sin tocar las conexiones originales.

</details>

### D06 · Restaurar el grafo

MERGE busca un patrón antes de crearlo. La clave única del nombre evita duplicar las aldeas. Los cambios del grafo sobreviven a reinicios en su volumen.

**Práctica**. Vuelve a ejecutar el atajo y comprueba que el mapa solo contiene uno. Ejecuta explorar.py restaurar y después explorar.py invalidar. Confirma que vuelves a pasar por Hatelia.

¿Qué debe borrar la operación de restauración?

<details><summary>Comprobar</summary>

Solo el camino temporal marcado. Al conservar los caminos originales reaparece el recorrido por Hatelia cuando se invalida la copia anterior.

</details>

## 3 · Redis en funcionamiento · El mapa de Beedle

[Referencia](https://redis.io/docs/latest/commands/ttl/)

### D07 · Primer acceso y acierto

La aplicación busca una clave por destino. Cuando falta, pide la ruta a Neo4j y almacena su respuesta en Redis durante un minuto.

**Práctica**. Ejecuta explorar.py invalidar. Consulta Tarrey dos veces. Anota el origen de la primera y la segunda respuesta y usa explorar.py cache para ver el valor guardado.

¿Qué origen debe indicar la segunda consulta inmediata?

<details><summary>Comprobar</summary>

Redis. Se reutilizan los nombres de las paradas previamente calculadas. La decisión de compra sigue consultando el inventario.

</details>

### D08 · Tiempo de vida

TTL devuelve la vida restante en segundos. La lectura de la ruta no renueva el plazo. Una clave ausente devuelve −2 y una clave sin vencimiento devuelve −1.

**Práctica**. Usa explorar.py cache, espera más de 60 segundos y repítelo. Consulta de nuevo en la tienda. Como ampliación, cambia la duración en Caravana.java y reconstruye el mercado.

Pasado un minuto sin recargar la clave, ¿qué esperas al consultar su TTL?

<details><summary>Comprobar</summary>

−2. La clave desaparece y la próxima consulta tiene que reconstruirla desde el grafo.

</details>

### D09 · La ruta desactualizada

Un cambio en Neo4j no modifica de inmediato una respuesta ya guardada. Invalidar solo el destino afectado reduce la cantidad de lecturas que vuelven al origen.

**Práctica**. Con la caché recién llena crea el atajo. Compara antes y después de invalidar. Al terminar restaura el grafo y vuelve a invalidar. El verificador necesita el recorrido original.

¿Qué clave retiras para actualizar Tarrey?

<details><summary>Comprobar</summary>

ruta:v1:Tarrey. Una invalidación selectiva fuerza una lectura actualizada. Si la caché falla, el mercado intenta consultar el grafo directamente.

</details>

## 4 · MongoDB y recuperación · La caja de Tarrey

[Referencia](https://www.mongodb.com/docs/manual/core/index-unique/)

### D10 · Documento histórico

Cada recibo contiene nombre, unidades, total y ruta tal como se confirmaron. El campo _id relaciona el documento con el identificador del pedido.

**Práctica**. Ejecuta verificar.py. La prueba registra dos unidades en una venta y cambia después el precio. Usa explorar.py ventas para localizar el comprobante de 32 rupias.

¿Qué importe debe conservar el recibo de dos elixires de 16 aunque el precio cambie a 20?

<details><summary>Comprobar</summary>

32 rupias. La copia histórica utiliza el total de la transacción. Volver a calcular con la tarifa actual alteraría lo pagado.

</details>

### D11 · Agregaciones y reintentos

La agrupación por destino suma documentos e importes. Si se pierde una respuesta, repetir la misma clave y contenido devuelve la venta anterior sin volver a descontar.

**Práctica**. Compara explorar.py ventas antes y después de comprar una unidad para Akkala. Debe crecer en uno su número de ventas. Revisa en verificar.py los casos de conflicto y de dos compradores del último frasco.

¿Qué debe ocurrir al repetir la misma clave con otra cantidad?

<details><summary>Comprobar</summary>

Conflicto 409. La clave identifica una sola intención. El índice único de MongoDB evita dos documentos del mismo pedido cuando se reentrega el mensaje.

</details>

### D12 · Entrega tras una caída

El descuento y la entrega pendiente se escriben juntos en H2. El publicador intenta guardar el comprobante en MongoDB y lo marca como entregado tras la confirmación. La lectura puede devolver 202 mientras espera.

**Práctica**. En tu copia de práctica ejecuta verificar.py --fallos. Comprueba el pedido pendiente, el recibo al volver el servicio y la consulta directa sin Redis. Revisa que los diez contenedores vuelvan a estar disponibles.

¿Qué evita perder la entrega cuando el servicio de recibos se detiene?

<details><summary>Comprobar</summary>

El registro pendiente en la misma transacción. Esta bandeja de salida permite reintentar. La operación de destino es idempotente. La consistencia entre la venta y su copia es eventual.

</details>