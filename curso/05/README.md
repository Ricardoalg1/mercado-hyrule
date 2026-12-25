# 5 · El archivo de la tienda · Akkala
- [M25 · El nombre de la aldea](M25/README.md)
- [M26 · El maestro de llaves](M26/README.md)
- [M27 · La ficha persistente](M27/README.md)
- [M28 · La clave del almacén](M28/README.md)
- [M29 · El libro de cambios](M29/README.md)
- [M30 · La guardia de la torre](M30/README.md)

## Misión integradora · La guardia de la torre
python3 taller.py integrar 5 · Convierte la fila persistida al objeto de dominio. Edita aprendiz-hyrule/src/main/java/dev/sinesas/hyrule/BazarConfig.java, línea 54. Valida con mvn -f aprendiz-hyrule/pom.xml clean verify. Compara con proyecto-integrador/src/main/java/dev/sinesas/hyrule/BazarConfig.java.

Ejecuta JourneyTest.health. Revisa 200 en salud, 403 para el viajero en métricas y 200 para el administrador simulado.
Trabaja en una copia del proyecto-integrador. Conserva un ejemplo del antes y el después. Compara con el módulo correspondiente de la referencia.

## Desafío final
Configura la exposición para health y metrics, y comprueba si el nombre dado está incluido. Añade un caso distinto a pruebas/casos.json de M30 y predice el resultado antes de ejecutarlo.
[Referencia](M30/solucion/Main.java)

## Evaluación
Ejecuta python3 taller.py verificar --capitulo 5 y luego python3 taller.py evaluar --capitulo 5.
