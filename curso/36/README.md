# 36 · 7 · RabbitMQ · Paquetes para Tarrey
- [R07 · Una tarea por paquete](R07/README.md)
- [R08 · Entrega con confirmación](R08/README.md)
- [R09 · Un pedido, un paquete](R09/README.md)

## Misión integradora · Un pedido, un paquete
python3 taller.py integrar 36 · Comprueba la confirmación del broker antes de aceptar la tarea. Edita aprendiz-hyrule/despacho/src/main/java/dev/sinesas/Despacho.java, línea 37. Valida con python3 aprendiz-hyrule/iniciar.py y después python3 aprendiz-hyrule/verificar.py. Compara con proyecto-integrador/despacho/src/main/java/dev/sinesas/Despacho.java.

Ejecuta python3 verificar.py --red. Si aún falta R10, la última comprobación del circuito debe fallar. Busca Evento repetido. Compara posición, repeticiones y preparaciones antes y después. Revisa el bloqueo en Salidas.tomar.
Trabaja en una copia del proyecto-integrador. Conserva un ejemplo del antes y el después. Compara con el módulo correspondiente de la referencia.

## Desafío final
Cada tarea tiene pedido:partición:offset. Cuenta paquetes únicos por pedido incluso si cambió la posición de Kafka. Añade un caso distinto a pruebas/casos.json de R09 y predice el resultado antes de ejecutarlo.
[Referencia](R09/solucion/Main.java)

## Evaluación
Ejecuta python3 taller.py verificar --capitulo 36 y luego python3 taller.py evaluar --capitulo 36.
