# 45 · Spring Boot · Persistencia · Archivo real
- [F31 · Una llave por encargo](F31/README.md)
- [F32 · Páginas de encargos](F32/README.md)
- [F33 · Cerrar la compra](F33/README.md)
- [F34 · Una sola entrega](F34/README.md)
- [F35 · Dos viajeros a la vez](F35/README.md)
- [F36 · El recibo exacto](F36/README.md)

## Misión integradora · El recibo exacto
python3 taller.py integrar 45 · Declara la identidad persistente del artículo. Edita aprendiz-hyrule/src/main/java/dev/sinesas/hyrule/BazarConfig.java, línea 46. Valida con mvn -f aprendiz-hyrule/pom.xml clean verify. Compara con proyecto-integrador/src/main/java/dev/sinesas/hyrule/BazarConfig.java.

Consulta un pedido y comprueba que buyer y version no aparecen en la respuesta.
Trabaja en una copia del proyecto-integrador. Conserva un ejemplo del antes y el después. Compara con el módulo correspondiente de la referencia.

## Desafío final
Genera un DTO de salida con el artículo y el total. Omite el comprador del segundo argumento. Añade un caso distinto a pruebas/casos.json de F36 y predice el resultado antes de ejecutarlo.
[Referencia](F36/solucion/Main.java)

## Evaluación
Ejecuta python3 taller.py verificar --capitulo 45 y luego python3 taller.py evaluar --capitulo 45.
