# N07 · Map de suministros
Bosque Kolog · Intermedia · 15 min · 10.36.49

Un mapa conserva una asociación por clave. merge registra el primer valor o combina el anterior con el nuevo. TreeMap mantiene las claves ordenadas y cuesta O(log n) por inserción.

## Ensayo guiado
var m=new HashMap<String,Integer>();
m.merge("A",3,Integer::sum); // 3
m.merge("A",4,Integer::sum); // 7

## Encargo
Cuenta las apariciones de cada artículo y muestra el mapa ordenado.

Abre curso/61/N07/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N07
python3 taller.py ejecutar N07 -- pan sal pan
python3 taller.py pista N07 --nivel 1
python3 taller.py verificar N07
~~~

## Entradas y salidas
- ['pan', 'sal', 'pan'] → {pan=2, sal=1}
- [] → {}
- ['uva', 'uva'] → {uva=2}

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['pan', 'sal', 'pan']?

<details><summary>Explicación tras intentarlo</summary>

Cada aparición aporta una unidad incluso cuando la clave ya existe. Un mapa conserva una asociación por clave. merge registra el primer valor o combina el anterior con el nuevo. TreeMap mantiene las claves ordenadas y cuesta O(log n) por inserción.

[Solución de referencia](solucion/Main.java)
</details>
