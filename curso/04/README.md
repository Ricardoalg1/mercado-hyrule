# 4 · La puerta del mercado · Ciudadela
- [M19 · El tablón de encargos](M19/README.md)
- [M20 · Consultar el mostrador](M20/README.md)
- [M21 · La solicitud incompleta](M21/README.md)
- [M22 · Un escudo en la vitrina](M22/README.md)
- [M23 · El precio de mañana](M23/README.md)
- [M24 · Retirar la ficha de prueba](M24/README.md)

## Misión integradora · Retirar la ficha de prueba
python3 taller.py integrar 4 · Devuelve 201 con la ubicación de la ficha y su representación. Edita aprendiz-hyrule/src/main/java/dev/sinesas/hyrule/ProductoController.java, línea 36. Valida con mvn -f aprendiz-hyrule/pom.xml clean verify. Compara con proyecto-integrador/src/main/java/dev/sinesas/hyrule/ProductoController.java.

Usa solo la base temporal del laboratorio. Borra el ID 73 y verifica que una lectura posterior devuelve 404.
Trabaja en una copia del proyecto-integrador. Conserva un ejemplo del antes y el después. Compara con el módulo correspondiente de la referencia.

## Desafío final
Si se borró la ficha devuelve una respuesta sin contenido. Si no existía, devuelve 404. Imprime el estado. Añade un caso distinto a pruebas/casos.json de M24 y predice el resultado antes de ejecutarlo.
[Referencia](M24/solucion/Main.java)

## Evaluación
Ejecuta python3 taller.py verificar --capitulo 4 y luego python3 taller.py evaluar --capitulo 4.
