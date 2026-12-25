# 37 · 8 · Circuit Breaker · El puente de Akkala
- [R10 · Tres fallos consecutivos](R10/README.md)
- [R11 · El guardia del puente](R11/README.md)
- [R12 · La feria vuelve a abrir](R12/README.md)

## Misión integradora · La feria vuelve a abrir
python3 taller.py integrar 37 · Espera diez segundos y deja pasar una solicitud de prueba. Edita aprendiz-hyrule/src/main/java/dev/sinesas/hyrule/Caravana.java, línea 80. Valida con python3 aprendiz-hyrule/iniciar.py y después python3 aprendiz-hyrule/verificar.py. Compara con proyecto-integrador/src/main/java/dev/sinesas/hyrule/Caravana.java.

Ejecuta python3 verificar.py --fallos --red. Anota qué siguió disponible en cada pausa. Compara las recuperaciones de Kafka y RabbitMQ. Termina con docker compose ps y comprueba en el bazar una compra para Akkala, su recibo y su preparación.
Trabaja en una copia del proyecto-integrador. Conserva un ejemplo del antes y el después. Compara con el módulo correspondiente de la referencia.

## Desafío final
Tras abrir el circuito espera x segundos. Si y segundos ya bastan permite una sonda. Devuelve OPEN si sigue esperando o falla (z=0), CLOSED si la sonda pasa (z=1). Añade un caso distinto a pruebas/casos.json de R12 y predice el resultado antes de ejecutarlo.
[Referencia](R12/solucion/Main.java)

## Evaluación
Ejecuta python3 taller.py verificar --capitulo 37 y luego python3 taller.py evaluar --capitulo 37.
