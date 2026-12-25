# P10 · Compuertas de CI
Torre de Hatelia · Avanzada · 17 min · 10.36.49

Una canalización de integración continua automatiza tareas repetibles sobre cada revisión. Una dependencia explícita entre etapas impide empaquetar una revisión que falla. El despliegue continuo añade promoción entre ambientes.

## Ensayo guiado
Compilar → Pruebas → Paquete. Si el segundo paso falla, el tercero queda bloqueado.

## Encargo
Recibes resultados en orden de compilación, pruebas y análisis. Devuelve el primer índice desde uno que difiere de ok o publicar.

Abre curso/83/P10/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar P10
python3 taller.py ejecutar P10 -- ok ok ok
python3 taller.py pista P10 --nivel 1
python3 taller.py verificar P10
~~~

## Entradas y salidas
- ['ok', 'ok', 'ok'] → publicar
- ['fallo', 'ok', 'ok'] → 1
- ['ok', 'fallo', 'fallo'] → 2
- ['ok', 'ok', 'fallo'] → 3

## Comprueba tu razonamiento
¿Dónde se detiene una canalización con una prueba fallida?

<details><summary>Explicación tras intentarlo</summary>

El primer fallo es la causa prioritaria. Evita promover cualquier revisión cuando una comprobación obligatoria no se completó.

[Solución de referencia](solucion/Main.java)
</details>
