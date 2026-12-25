# 35 · 6 · Kafka · El registro de ventas de Hatelia
- [R04 · La venta pendiente](R04/README.md)
- [R05 · Dos caminos para ventas.v1](R05/README.md)
- [R06 · La espera del despacho](R06/README.md)

## Misión integradora · La espera del despacho
python3 taller.py integrar 35 · Publica con clave estable y espera confirmación hasta ocho segundos. Edita aprendiz-hyrule/src/main/java/dev/sinesas/hyrule/Relevo.java, línea 61. Valida con python3 aprendiz-hyrule/iniciar.py y después python3 aprendiz-hyrule/verificar.py. Compara con proyecto-integrador/src/main/java/dev/sinesas/hyrule/Relevo.java.

Si usas la copia sin completar R07, mide solo el retraso y repite esta misión al terminar R07. Ejecuta python3 observar.py grupo. Detén solo despacho con docker compose stop despacho. Compra una unidad, confirma Kafka publicado y vuelve a medir. Ejecuta docker compose start despacho y repite hasta ver LAG cero. Comprueba una preparación.
Trabaja en una copia del proyecto-integrador. Conserva un ejemplo del antes y el después. Compara con el módulo correspondiente de la referencia.

## Desafío final
Calcula lag de Kafka con offset final exclusivo x y siguiente offset confirmado y. Responde fuera si el confirmado supera al final. Añade un caso distinto a pruebas/casos.json de R06 y predice el resultado antes de ejecutarlo.
[Referencia](R06/solucion/Main.java)

## Evaluación
Ejecuta python3 taller.py verificar --capitulo 35 y luego python3 taller.py evaluar --capitulo 35.
