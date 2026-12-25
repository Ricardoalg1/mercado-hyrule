# 48 · Spring Boot · Fiabilidad · Atalaya del mercado
- [F49 · El anuncio del pedido](F49/README.md)
- [F50 · Esperar la confirmación](F50/README.md)
- [F51 · El contador del gremio](F51/README.md)
- [F52 · El centinela](F52/README.md)
- [F53 · La señal interrumpida](F53/README.md)
- [F54 · Mensajería duradera](F54/README.md)

## Misión integradora · Mensajería duradera
python3 taller.py integrar 48 · Distingue un alta de la repetición de una orden. Edita aprendiz-hyrule/src/main/java/dev/sinesas/hyrule/Orders.java, línea 64. Valida con mvn -f aprendiz-hyrule/pom.xml clean verify. Compara con proyecto-integrador/src/main/java/dev/sinesas/hyrule/Orders.java.

Diseña la tabla de eventos con ID único, estado, intentos y próxima ejecución. Incluye la deduplicación.
Trabaja en una copia del proyecto-integrador. Conserva un ejemplo del antes y el después. Compara con el módulo correspondiente de la referencia.

## Desafío final
Simula una transacción de pedido y evento en H2. Confirma solo con ok y cuenta eventos publicados. Añade un caso distinto a pruebas/casos.json de F54 y predice el resultado antes de ejecutarlo.
[Referencia](F54/solucion/Main.java)

## Evaluación
Ejecuta python3 taller.py verificar --capitulo 48 y luego python3 taller.py evaluar --capitulo 48.
