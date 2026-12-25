# J04 · Inventario por aldea
Kakariko · Intermedia · 17 min · 10.36.49

Los streams permiten agrupar sin modificar el origen. Al indexar con toMap, dos elementos con la misma clave necesitan una regla de combinación.

## Ensayo guiado
var visitas = new TreeMap<String,Integer>(); // Orden natural de los nombres
visitas.merge("Lago",2,Integer::sum); // No hay valor previo, guarda 2
visitas.merge("Lago",5,Integer::sum); // Sustituye 2 por 7

## Encargo
Suma cantidades por aldea. Cada argumento tiene forma aldea:cantidad. Imprime el mapa por orden alfabético.

Abre curso/08/J04/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J04
python3 taller.py ejecutar J04 -- K:3 K:5
python3 taller.py pista J04 --nivel 1
python3 taller.py verificar J04
~~~

## Entradas y salidas
- ['K:3', 'K:5'] → {K=8}
- ['B:0', 'A:2'] → {A=2, B=0}
- [] → {}
- ['K:5', 'K:3'] → {K=8}

## Comprueba tu razonamiento
Dos despachos de 3 y 5 comparten ID. ¿Cómo acumulas ambos?

<details><summary>Explicación tras intentarlo</summary>

Una misma aldea puede llegar dos veces. Combina el valor anterior y el nuevo en lugar de reemplazarlo. TreeMap ordena las claves.

[Solución de referencia](solucion/Main.java)
</details>
