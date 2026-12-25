# E06 · Servicios sin estado local
Puestos de Kakariko · Avanzada · 14 min · 10.36.49

Un reintento puede caer en otro puesto. Los recibos privados de Lote viven en una JVM. Escalarla sin mover ese estado permite confirmar dos veces.

## Ensayo guiado
var agenda = new HashSet<String>(); // Simula un registro compartido
agenda.add("pase-8"); // El primer nodo acepta la visita
boolean nueva = agenda.add("pase-8"); // La réplica recibe false y evita repetirla

## Encargo
Cada token servidor:pedido llega a una réplica. Cuenta pedidos únicos del mercado sin importar qué réplica los atendió.

Abre curso/22/E06/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E06
python3 taller.py ejecutar E06 -- A:1 B:1
python3 taller.py pista E06 --nivel 1
python3 taller.py verificar E06
~~~

## Entradas y salidas
- ['A:1', 'B:1'] → 1
- ['A:1', 'B:2'] → 2
- [] → 0
- ['A:1', 'B:1', 'B:2'] → 2

## Comprueba tu razonamiento
¿Dónde debe imponerse la unicidad de la reserva entre nodos?

<details><summary>Explicación tras intentarlo</summary>

La clave global elimina la dependencia del servidor. En producción, el registro compartido requiere además una escritura atómica.

[Solución de referencia](solucion/Main.java)
</details>
