# Mercado de Hyrule 10.36.49

Taller local de la Academia de Hyrule. El catálogo compartido está en `curso.json`. Cada misión tiene instrucciones, un archivo independiente con TODO, casos de prueba y una solución de referencia. El proyecto completo de diez servicios está en `proyecto-integrador`. La copia `aprendiz-hyrule` se crea al iniciar una misión integradora.

## Primeros pasos en Mac

Abre esta carpeta en VS Code. Necesitas Python 3.10 o superior y JDK 21. Para las lecciones web se necesita Node compatible con Angular. El proyecto integrador requiere Docker Desktop.

```sh
python3 taller.py diagnostico
python3 taller.py listar
python3 taller.py info M01
python3 taller.py ejecutar M01 -- 0
python3 taller.py verificar M01
python3 taller.py verificar --capitulo 1
python3 taller.py progreso
```

Sustituye el TODO en la ruta que muestra `info`. Ejecuta y verifica desde la raíz. `pista`, `solucion`, `evaluar`, `integrar`, `importar`, `reiniciar` y `ayuda` ofrecen los siguientes pasos. `reiniciar` pide el ID y respalda los cambios. `progreso.json` permanece local hasta que lo importes en la academia o lo sincronices mediante tu cuenta. La solución se consulta por decisión del estudiante y no completa la misión.

La base de datos y las contraseñas del mercado integrador se configuran mediante `proyecto-integrador/preparar.py`. Lee su `LEEME.md` antes de ejecutar Docker Compose.
