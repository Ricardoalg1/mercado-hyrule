# 33 · 4 · MongoDB y recuperación · La caja de Tarrey
- [D10 · Documento histórico](D10/README.md)
- [D11 · Agregaciones y reintentos](D11/README.md)
- [D12 · Entrega tras una caída](D12/README.md)

## Misión integradora · Entrega tras una caída
python3 taller.py integrar 33 · Inserta el documento y devuelve el estado de creación. Edita aprendiz-hyrule/recibos/src/main/java/dev/sinesas/Recibos.java, línea 32. Valida con python3 aprendiz-hyrule/iniciar.py y después python3 aprendiz-hyrule/verificar.py. Compara con proyecto-integrador/recibos/src/main/java/dev/sinesas/Recibos.java.

En tu copia de práctica ejecuta verificar.py --fallos. Comprueba el pedido pendiente, el recibo al volver el servicio y la consulta directa sin Redis. Revisa que los diez contenedores vuelvan a estar disponibles.
Trabaja en una copia del proyecto-integrador. Conserva un ejemplo del antes y el después. Compara con el módulo correspondiente de la referencia.

## Desafío final
Un recibo pendiente se reintenta en cada turno. Devuelve el índice desde uno del primer turno disponible (ok) o pendiente si todos fallan. Añade un caso distinto a pruebas/casos.json de D12 y predice el resultado antes de ejecutarlo.
[Referencia](D12/solucion/Main.java)

## Evaluación
Ejecuta python3 taller.py verificar --capitulo 33 y luego python3 taller.py evaluar --capitulo 33.
