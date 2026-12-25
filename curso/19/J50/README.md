# J50 · Sonda de disponibilidad
Astillero de Lurelin · Avanzada · 15 min · 10.36.49

Readiness decide si la instancia debe recibir tráfico. Liveness indica si necesita reinicio. Una dependencia compartida caída puede provocar reinicios masivos si se usa sin criterio.

## Ensayo guiado
boolean arranque = true, datos = false; // El proceso vive, aún carga el catálogo
boolean acepta = arranque && datos; // false, espera antes de enviar tráfico

## Encargo
Recibes liveness y readiness (1 o 0). Indica reiniciar si falla la primera, retirar si solo falla la segunda o servir.

Abre curso/19/J50/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J50
python3 taller.py ejecutar J50 -- 1 1
python3 taller.py pista J50 --nivel 1
python3 taller.py verificar J50
~~~

## Entradas y salidas
- ['1', '1'] → servir
- ['1', '0'] → retirar
- ['0', '0'] → reiniciar
- ['0', '1'] → reiniciar

## Comprueba tu razonamiento
¿Qué señal retira una réplica del reparto durante el arranque?

<details><summary>Explicación tras intentarlo</summary>

Una instancia viva puede tardar en estar lista. Quitar tráfico es más suave que reiniciar.

[Solución de referencia](solucion/Main.java)
</details>
