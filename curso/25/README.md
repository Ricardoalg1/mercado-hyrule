# 25 · Fiabilidad · Torres de vigilancia
- [E24 · Redundancia](E24/README.md)
- [E25 · Límites de tráfico](E25/README.md)
- [E26 · Tiempo límite y reintentos](E26/README.md)
- [E27 · Observabilidad](E27/README.md)

## Misión integradora · Observabilidad
python3 taller.py integrar 25 · Conserva la demanda y devuelve el balance de pendientes. Edita aprendiz-hyrule/src/main/java/dev/sinesas/hyrule/Feria.java, línea 24. Valida con mvn -f aprendiz-hyrule/pom.xml clean verify. Compara con proyecto-integrador/src/main/java/dev/sinesas/hyrule/Feria.java.

Define tasa, errores y p95 del bazar. Dibuja una traza con espera de conexión, SQL y respuesta.
Trabaja en una copia del proyecto-integrador. Conserva un ejemplo del antes y el después. Compara con el módulo correspondiente de la referencia.

## Desafío final
Calcula p95 de una serie no vacía de milisegundos por rango más cercano. Usa el elemento de posición techo(0.95 × n) contada desde uno. Añade un caso distinto a pruebas/casos.json de E27 y predice el resultado antes de ejecutarlo.
[Referencia](E27/solucion/Main.java)

## Evaluación
Ejecuta python3 taller.py verificar --capitulo 25 y luego python3 taller.py evaluar --capitulo 25.
