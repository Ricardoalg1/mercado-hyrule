# J54 · Diagnóstico global
Observatorio de Purah · Avanzada · 16 min · 10.36.49

Hooks.onOperatorDebug() captura información durante el ensamblado y puede encarecerlo. ReactorDebugAgent instrumenta clases para aportar contexto con otro coste operativo.

## Ensayo guiado
reactor.core.publisher.Hooks.onOperatorDebug(); // Registra el montaje de flujos posteriores
try { Mono.just(7).subscribe(System.out::println); } // El consumidor recibe 7
finally { reactor.core.publisher.Hooks.resetOnOperatorDebug(); } // Se desactiva el rastreo global

## Encargo
Activa el diagnóstico global antes de crear un Mono del argumento. Imprime su valor y restaura siempre el hook en finally.

Abre curso/20/J54/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J54
python3 taller.py ejecutar J54 -- A
python3 taller.py pista J54 --nivel 1
python3 taller.py verificar J54
~~~

## Entradas y salidas
- ['A'] → A
- ['prueba'] → prueba
- ['Orni'] → Orni
- ['9'] → 9

## Comprueba tu razonamiento
¿Cuándo activarías el hook para investigar la construcción del flujo?

<details><summary>Explicación tras intentarlo</summary>

El hook necesita observar el ensamblado. Libera la configuración aunque falle la suscripción.

[Solución de referencia](solucion/Main.java)
</details>
