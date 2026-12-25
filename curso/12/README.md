# 12 · 4 · Persistencia y concurrencia · Archivo de Akkala
- [J19 · Una fuente de datos](J19/README.md)
- [J20 · La identidad de la fila](J20/README.md)
- [J21 · Última unidad en dos JVM](J21/README.md)
- [J22 · Consultas acotadas](J22/README.md)

## Misión integradora · Consultas acotadas
python3 taller.py integrar 12 · Añade control optimista de versiones a la fila. Edita aprendiz-hyrule/src/main/java/dev/sinesas/hyrule/BazarConfig.java, línea 47. Valida con mvn -f aprendiz-hyrule/pom.xml clean verify. Compara con proyecto-integrador/src/main/java/dev/sinesas/hyrule/BazarConfig.java.

Diseña una lista de veinte artículos con su aldea. Compara consultas antes y después de una proyección y añade orden estable por ID.
Trabaja en una copia del proyecto-integrador. Conserva un ejemplo del antes y el después. Compara con el módulo correspondiente de la referencia.

## Desafío final
Calcula cuántas consultas ahorras al reemplazar una consulta inicial y una por ficha por una única proyección. Recibes el tamaño del lote. Añade un caso distinto a pruebas/casos.json de J22 y predice el resultado antes de ejecutarlo.
[Referencia](J22/solucion/Main.java)

## Evaluación
Ejecuta python3 taller.py verificar --capitulo 12 y luego python3 taller.py evaluar --capitulo 12.
