# 80 · SQL y migraciones · Archivo de Akkala
- [P01 · Claves de la aldea](P01/README.md)
- [P02 · Consultas JDBC parametrizadas](P02/README.md)
- [P03 · Migración del inventario](P03/README.md)

## Misión integradora · Migración del inventario


Añade la columna stock INT NOT NULL con valor predeterminado x. Ejecuta la misma migración dos veces con IF NOT EXISTS y lee el stock del artículo existente.
Trabaja en una copia del proyecto-integrador. Conserva un ejemplo del antes y el después. Compara con el módulo correspondiente de la referencia.

## Desafío final
Añade la columna stock INT NOT NULL con valor predeterminado x. Ejecuta la misma migración dos veces con IF NOT EXISTS y lee el stock del artículo existente. Añade un caso distinto a pruebas/casos.json de P03 y predice el resultado antes de ejecutarlo.
[Referencia](P03/solucion/Main.java)

## Evaluación
Ejecuta python3 taller.py verificar --capitulo 80 y luego python3 taller.py evaluar --capitulo 80.
