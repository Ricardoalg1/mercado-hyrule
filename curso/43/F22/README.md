# F22 · La libreta pequeña
Gremio de mercaderes · Intermedia · 16 min · 10.36.49

El calculador solo necesita consultar precios. Una interfaz pequeña evita depender de operaciones administrativas.

## Ensayo guiado
interface Lector { String nombre(long id); }

## Encargo
Define un contrato mínimo que consulte el precio de una fruta por su nombre.

Abre curso/43/F22/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F22
python3 taller.py ejecutar F22 -- manzana
python3 taller.py pista F22 --nivel 1
python3 taller.py verificar F22
~~~

## Entradas y salidas
- ['manzana'] → 7
- ['pera'] → 5
- ['otra'] → 0

## Comprueba tu razonamiento
Completa el único método del catálogo del laboratorio.

<details><summary>Explicación tras intentarlo</summary>

Una interfaz funcional tiene una única operación abstracta. El consumidor conoce una consulta y no necesita implementar ni borrar productos.

[Solución de referencia](solucion/Main.java)
</details>
