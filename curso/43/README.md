# 43 · SOLID aplicado · Gremio de mercaderes
- [F19 · Separar el mostrador](F19/README.md)
- [F20 · Precios de festival](F20/README.md)
- [F21 · El pacto de la tienda](F21/README.md)
- [F22 · La libreta pequeña](F22/README.md)
- [F23 · El proveedor intercambiable](F23/README.md)
- [F24 · El límite de rupias](F24/README.md)

## Misión integradora · El límite de rupias
python3 taller.py integrar 43 · Busca por ID sin exponer la colección interna. Edita aprendiz-hyrule/src/main/java/dev/sinesas/hyrule/ProductoRepository.java, línea 18. Valida con mvn -f aprendiz-hyrule/pom.xml clean verify. Compara con proyecto-integrador/src/main/java/dev/sinesas/hyrule/ProductoRepository.java.

Usa Integer.MAX_VALUE y dos unidades. Exige ArithmeticException.
Trabaja en una copia del proyecto-integrador. Conserva un ejemplo del antes y el después. Compara con el módulo correspondiente de la referencia.

## Desafío final
Multiplica el precio por las unidades y detecta desbordamiento. Añade un caso distinto a pruebas/casos.json de F24 y predice el resultado antes de ejecutarlo.
[Referencia](F24/solucion/Main.java)

## Evaluación
Ejecuta python3 taller.py verificar --capitulo 43 y luego python3 taller.py evaluar --capitulo 43.
