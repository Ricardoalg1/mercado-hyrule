# 6 · Pases de la ciudad · Desierto Gerudo
- [M31 · Viajar sin sesión](M31/README.md)
- [M32 · El permiso del mercado](M32/README.md)
- [M33 · La entrada de la viajera](M33/README.md)
- [M34 · El destinatario del sello](M34/README.md)
- [M35 · El reloj de arena](M35/README.md)
- [M36 · El pase de un solo viajero](M36/README.md)

## Misión integradora · El pase de un solo viajero
python3 taller.py integrar 6 · Entrega el pase sin permitir almacenamiento en caché. Edita aprendiz-hyrule/src/main/java/dev/sinesas/hyrule/Pase.java, línea 89. Valida con mvn -f aprendiz-hyrule/pom.xml clean verify. Compara con proyecto-integrador/src/main/java/dev/sinesas/hyrule/Pase.java.

Comprueba Cache-Control en la prueba de emisión. La clave de firma temporal se regenera en cada arranque del laboratorio.
Trabaja en una copia del proyecto-integrador. Conserva un ejemplo del antes y el después. Compara con el módulo correspondiente de la referencia.

## Desafío final
Responde con no-store al emitir un pase y no-cache para el catálogo. Imprime el valor de la cabecera. Añade un caso distinto a pruebas/casos.json de M36 y predice el resultado antes de ejecutarlo.
[Referencia](M36/solucion/Main.java)

## Evaluación
Ejecuta python3 taller.py verificar --capitulo 6 y luego python3 taller.py evaluar --capitulo 6.
