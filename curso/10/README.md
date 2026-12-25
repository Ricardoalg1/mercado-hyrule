# 10 · 2 · Herramientas y reproducibilidad · Laboratorio de Hatelia
- [J11 · Maven frente a Gradle](J11/README.md)
- [J12 · Java y Kotlin](J12/README.md)
- [J13 · Initializr y compatibilidad](J13/README.md)
- [J14 · Del IDE al proceso](J14/README.md)

## Misión integradora · Del IDE al proceso
python3 taller.py integrar 10 · Arranca el contexto desde el método principal. Edita aprendiz-hyrule/src/main/java/dev/sinesas/hyrule/HyruleApp.java, línea 15. Valida con mvn -f aprendiz-hyrule/pom.xml clean verify. Compara con proyecto-integrador/src/main/java/dev/sinesas/hyrule/HyruleApp.java.

Inicia ambas variantes con catalogo.nombre=Tarrey. Verifica el mismo cartel autenticado y evita almacenar la clave en el proyecto.
Trabaja en una copia del proyecto-integrador. Conserva un ejemplo del antes y el después. Compara con el módulo correspondiente de la referencia.

## Desafío final
Lee catalogo.nombre de los argumentos --clave=valor de Spring o usa Kakariko si falta. Añade un caso distinto a pruebas/casos.json de J14 y predice el resultado antes de ejecutarlo.
[Referencia](J14/solucion/Main.java)

## Evaluación
Ejecuta python3 taller.py verificar --capitulo 10 y luego python3 taller.py evaluar --capitulo 10.
