# 3 · Puertos y reglas del puesto · Hatelia
- [M13 · La ficha desaparecida](M13/README.md)
- [M14 · Los estantes de Purah](M14/README.md)
- [M15 · Dos tenderos, una casilla](M15/README.md)
- [M16 · El relevo del tendero](M16/README.md)
- [M17 · Mercancía disponible](M17/README.md)
- [M18 · La oferta del arco](M18/README.md)

## Misión integradora · La oferta del arco
python3 taller.py integrar 3 · Delega la consulta de fichas al repositorio y devuelve solo las que tengan stock positivo. Edita aprendiz-hyrule/src/main/java/dev/sinesas/hyrule/ProductoRepository.java, línea 28. Valida con mvn -f aprendiz-hyrule/pom.xml clean verify. Compara con proyecto-integrador/src/main/java/dev/sinesas/hyrule/ProductoRepository.java.

Prueba dos arcos de 40 con stock 2. Debes obtener 80. Pedir tres devuelve un resultado vacío y no descuenta stock.
Trabaja en una copia del proyecto-integrador. Conserva un ejemplo del antes y el después. Compara con el módulo correspondiente de la referencia.

## Desafío final
Recibe precio, stock y cantidad solicitada. Cotiza sin modificar existencias o devuelve -1 si faltan. Añade un caso distinto a pruebas/casos.json de M18 y predice el resultado antes de ejecutarlo.
[Referencia](M18/solucion/Main.java)

## Evaluación
Ejecuta python3 taller.py verificar --capitulo 3 y luego python3 taller.py evaluar --capitulo 3.
