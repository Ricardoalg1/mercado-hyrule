# 23 · Datos y almacenamiento · Archivo de la Ciudadela
- [E09 · SQL y NoSQL](E09/README.md)
- [E10 · Índices compuestos](E10/README.md)
- [E11 · Motores de almacenamiento](E11/README.md)
- [E12 · Replicación](E12/README.md)
- [E13 · Particiones](E13/README.md)
- [E14 · Hash consistente](E14/README.md)
- [E15 · Identificadores globales](E15/README.md)
- [E16 · CAP y consistencia](E16/README.md)
- [E17 · Consenso y liderazgo](E17/README.md)
- [E18 · Aislamiento](E18/README.md)
- [E19 · Archivos y medios](E19/README.md)

## Misión integradora · Archivos y medios
python3 taller.py integrar 23 · Respeta el presupuesto del almacén al enviar fallos de caché. Edita aprendiz-hyrule/src/main/java/dev/sinesas/hyrule/Feria.java, línea 23. Valida con mvn -f aprendiz-hyrule/pom.xml clean verify. Compara con proyecto-integrador/src/main/java/dev/sinesas/hyrule/Feria.java.

Diseña alta y borrado de una imagen de producto. Incluye limpieza de objetos huérfanos si falla la escritura de metadatos.
Trabaja en una copia del proyecto-integrador. Conserva un ejemplo del antes y el después. Compara con el módulo correspondiente de la referencia.

## Desafío final
Identifica imágenes que quedaron sin fila. Cada argumento +id sube un objeto y =id confirma su referencia. Muestra los huérfanos ordenados. Añade un caso distinto a pruebas/casos.json de E19 y predice el resultado antes de ejecutarlo.
[Referencia](E19/solucion/Main.java)

## Evaluación
Ejecuta python3 taller.py verificar --capitulo 23 y luego python3 taller.py evaluar --capitulo 23.
