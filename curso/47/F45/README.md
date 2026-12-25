# F45 · Los dos puentes
Observatorio de Akkala · Intermedia · 17 min · 10.36.49

Define los contratos desde el núcleo. Una implementación externa puede traducir llamadas a una tabla o un servicio remoto.

## Ensayo guiado
Catalogo fijo = k -> 3; // todas las claves dan 3

## Encargo
Adapta un mapa al puerto de catálogo y cotiza dos artículos. Si falta la ficha el valor de prueba es cero.

Abre curso/47/F45/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F45
python3 taller.py ejecutar F45 -- arco
python3 taller.py pista F45 --nivel 1
python3 taller.py verificar F45
~~~

## Entradas y salidas
- ['arco'] → 80
- ['pan'] → 8
- ['otro'] → 0

## Comprueba tu razonamiento
¿Qué representa Catalog para Pricing?

<details><summary>Explicación tras intentarlo</summary>

Solo el adaptador conoce la representación del mapa. La dependencia apunta al contrato. El adaptador implementa lo que necesita el negocio.

[Solución de referencia](solucion/Main.java)
</details>
