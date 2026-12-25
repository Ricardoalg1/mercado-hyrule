# 18 · 10 · Identidad y acceso · Puertas de Gerudo
- [J43 · Filtros y firewall](J43/README.md)
- [J44 · Formularios y sesiones](J44/README.md)
- [J45 · OpenID Connect](J45/README.md)
- [J46 · Permisos OAuth 2.0](J46/README.md)

## Misión integradora · Permisos OAuth 2.0
python3 taller.py integrar 18 · Asegura que los pases funcionen sin sesión de servidor. Edita aprendiz-hyrule/src/main/java/dev/sinesas/hyrule/Pase.java, línea 60. Valida con mvn -f aprendiz-hyrule/pom.xml clean verify. Compara con proyecto-integrador/src/main/java/dev/sinesas/hyrule/Pase.java.

Amplía BazarTest con un pase local de audiencia válida y alcance distinto. Espera 403 y conserva el caso sin pase.
Trabaja en una copia del proyecto-integrador. Conserva un ejemplo del antes y el después. Compara con el módulo correspondiente de la referencia.

## Desafío final
Convierte ámbitos de un JWT de aula en autoridades de Spring y comprueba SCOPE_bazar. Imprime 200 o 403. Añade un caso distinto a pruebas/casos.json de J46 y predice el resultado antes de ejecutarlo.
[Referencia](J46/solucion/Main.java)

## Evaluación
Ejecuta python3 taller.py verificar --capitulo 18 y luego python3 taller.py evaluar --capitulo 18.
