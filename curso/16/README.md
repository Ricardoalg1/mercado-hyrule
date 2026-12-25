# 16 · 8 · Reactor y E/S reactiva · Río Zora
- [J35 · Uno o muchos](J35/README.md)
- [J36 · Tomcat y Netty](J36/README.md)
- [J37 · R2DBC y H2](J37/README.md)
- [J38 · Plantillas y RSocket](J38/README.md)

## Misión integradora · Plantillas y RSocket
python3 taller.py integrar 16 · Transforma cada turno y etiqueta el flujo para el diagnóstico. Edita aprendiz-hyrule/src/main/java/dev/sinesas/hyrule/Feria.java, línea 42. Valida con mvn -f aprendiz-hyrule/pom.xml clean verify. Compara con proyecto-integrador/src/main/java/dev/sinesas/hyrule/Feria.java.

Dibuja un consumidor que cancela tras tres turnos. Decide cómo liberar la suscripción cuando el viajero cierre la vista.
Trabaja en una copia del proyecto-integrador. Conserva un ejemplo del antes y el después. Compara con el módulo correspondiente de la referencia.

## Desafío final
Cancela la suscripción tras tres señales. Muestra la lista recibida aunque el flujo sea más corto. Añade un caso distinto a pruebas/casos.json de J38 y predice el resultado antes de ejecutarlo.
[Referencia](J38/solucion/Main.java)

## Evaluación
Ejecuta python3 taller.py verificar --capitulo 16 y luego python3 taller.py evaluar --capitulo 16.
