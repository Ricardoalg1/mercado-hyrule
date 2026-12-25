# 28 · Entrega continua · Caravanas de Lurelin
- [E35 · Contratos y carga](E35/README.md)
- [E36 · Despliegue gradual](E36/README.md)

## Misión integradora · Despliegue gradual
python3 taller.py integrar 28 · Escucha el evento solo al confirmar la transacción. Edita aprendiz-hyrule/src/main/java/dev/sinesas/hyrule/Metrics.java, línea 14. Valida con mvn -f aprendiz-hyrule/pom.xml clean verify. Compara con proyecto-integrador/src/main/java/dev/sinesas/hyrule/Metrics.java.

Define etapas 5 %, 25 % y 100 %. Escribe los umbrales de errores, latencia y tiempo de observación.
Trabaja en una copia del proyecto-integrador. Conserva un ejemplo del antes y el después. Compara con el módulo correspondiente de la referencia.

## Desafío final
En una entrega gradual con porcentaje x, errores y por ciento y p95 z en ms, vuelve a 0 si errores >1 o p95 >300. Si cumple pasa de 5 a 25 o de 25 a 100. Añade un caso distinto a pruebas/casos.json de E36 y predice el resultado antes de ejecutarlo.
[Referencia](E36/solucion/Main.java)

## Evaluación
Ejecuta python3 taller.py verificar --capitulo 28 y luego python3 taller.py evaluar --capitulo 28.
