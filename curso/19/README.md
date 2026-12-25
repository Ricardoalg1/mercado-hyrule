# 19 · 11 · Distribución y despliegue · Astillero de Lurelin
- [J47 · Tres formas de entrega](J47/README.md)
- [J48 · De la terminal al IDE](J48/README.md)
- [J49 · Pack y Dive](J49/README.md)
- [J50 · Sonda de disponibilidad](J50/README.md)

## Misión integradora · Sonda de disponibilidad
python3 taller.py integrar 19 · Publica el recurso del arco y comprueba la ruta en el JAR. Edita aprendiz-hyrule/src/main/java/dev/sinesas/hyrule/HyruleApp.java, línea 48. Valida con mvn -f aprendiz-hyrule/pom.xml clean verify. Compara con proyecto-integrador/src/main/java/dev/sinesas/hyrule/HyruleApp.java.

Simula una réplica menos con tres puestos y 50 % de aciertos. Calcula la demanda que queda sin atender.
Trabaja en una copia del proyecto-integrador. Conserva un ejemplo del antes y el después. Compara con el módulo correspondiente de la referencia.

## Desafío final
Recibes liveness y readiness (1 o 0). Indica reiniciar si falla la primera, retirar si solo falla la segunda o servir. Añade un caso distinto a pruebas/casos.json de J50 y predice el resultado antes de ejecutarlo.
[Referencia](J50/solucion/Main.java)

## Evaluación
Ejecuta python3 taller.py verificar --capitulo 19 y luego python3 taller.py evaluar --capitulo 19.
