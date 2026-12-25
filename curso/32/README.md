# 32 · 3 · Redis en funcionamiento · El mapa de Beedle
- [D07 · Primer acceso y acierto](D07/README.md)
- [D08 · Tiempo de vida](D08/README.md)
- [D09 · La ruta desactualizada](D09/README.md)

## Misión integradora · La ruta desactualizada
python3 taller.py integrar 32 · Reconstruye el trayecto almacenado en Redis. Edita aprendiz-hyrule/src/main/java/dev/sinesas/hyrule/Caravana.java, línea 104. Valida con python3 aprendiz-hyrule/iniciar.py y después python3 aprendiz-hyrule/verificar.py. Compara con proyecto-integrador/src/main/java/dev/sinesas/hyrule/Caravana.java.

Con la caché recién llena crea el atajo. Compara antes y después de invalidar. Al terminar restaura el grafo y vuelve a invalidar. El verificador necesita el recorrido original.
Trabaja en una copia del proyecto-integrador. Conserva un ejemplo del antes y el después. Compara con el módulo correspondiente de la referencia.

## Desafío final
La caché empieza con una ruta de tres tramos. Procesa atajo que cambia el origen a uno e invalidar que vacía la copia. Devuelve la longitud en la siguiente lectura. Añade un caso distinto a pruebas/casos.json de D09 y predice el resultado antes de ejecutarlo.
[Referencia](D09/solucion/Main.java)

## Evaluación
Ejecuta python3 taller.py verificar --capitulo 32 y luego python3 taller.py evaluar --capitulo 32.
