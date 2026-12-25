# 34 · 5 · API Gateway · La puerta de Kakariko
- [R01 · Una puerta para el bazar](R01/README.md)
- [R02 · El pase del viajero](R02/README.md)
- [R03 · El sello de la caravana](R03/README.md)

## Misión integradora · El sello de la caravana
python3 taller.py integrar 34 · Conserva Host y añade la cabecera de la tienda al enrutar. Edita aprendiz-hyrule/gateway/src/main/java/dev/sinesas/Puerta.java, línea 25. Valida con python3 aprendiz-hyrule/iniciar.py y después python3 aprendiz-hyrule/verificar.py. Compara con proyecto-integrador/gateway/src/main/java/dev/sinesas/Puerta.java.

En Puerta.java añade al filtro de tienda una segunda cabecera X-Puesto con valor Kakariko. Reconstruye con python3 iniciar.py. Comprueba el sello en Red del navegador y compra una manzana. Conserva el ID para la siguiente misión.
Trabaja en una copia del proyecto-integrador. Conserva un ejemplo del antes y el después. Compara con el módulo correspondiente de la referencia.

## Desafío final
Crea una cabecera X-Puesto con el primer argumento, solo para respuestas de tienda según y=1. Imprime el valor o ausente. Añade un caso distinto a pruebas/casos.json de R03 y predice el resultado antes de ejecutarlo.
[Referencia](R03/solucion/Main.java)

## Evaluación
Ejecuta python3 taller.py verificar --capitulo 34 y luego python3 taller.py evaluar --capitulo 34.
