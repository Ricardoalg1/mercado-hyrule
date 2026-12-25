# 9 · 1 · Anatomía de Spring Boot · Forja de Goron
- [J07 · Starters y versiones](J07/README.md)
- [J08 · El JAR del mercader](J08/README.md)
- [J09 · Autoconfiguración condicional](J09/README.md)
- [J10 · Arranque de la feria](J10/README.md)

## Misión integradora · Arranque de la feria
python3 taller.py integrar 9 · Activa la autoconfiguración y el escaneo de componentes. Edita aprendiz-hyrule/src/main/java/dev/sinesas/hyrule/HyruleApp.java, línea 12. Valida con mvn -f aprendiz-hyrule/pom.xml clean verify. Compara con proyecto-integrador/src/main/java/dev/sinesas/hyrule/HyruleApp.java.

Localiza HyruleApp y Feria. Mueve el controlador en una copia, observa el fallo de feriaProtegida y revierte.
Trabaja en una copia del proyecto-integrador. Conserva un ejemplo del antes y el después. Compara con el módulo correspondiente de la referencia.

## Desafío final
Determina si el paquete del segundo argumento coincide con el paquete raíz o es un subpaquete suyo. Añade un caso distinto a pruebas/casos.json de J10 y predice el resultado antes de ejecutarlo.
[Referencia](J10/solucion/Main.java)

## Evaluación
Ejecuta python3 taller.py verificar --capitulo 9 y luego python3 taller.py evaluar --capitulo 9.
