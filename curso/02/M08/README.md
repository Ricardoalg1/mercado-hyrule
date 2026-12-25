# M08 · El oficio de tasador
Rancho Lon Lon · Inicial · 19 min · 10.36.49

Cotizable expresa una capacidad. ItemCatalogo puede cumplir ese contrato aunque delegue el precio en sus subclases. Una clase puede adoptar varias interfaces.

## Ensayo guiado
record Peso(int gramos) implements Pesable {} // gramos() cumple el contrato

## Encargo
Declara que la bebida cumple el contrato Cotizable. Calcula el precio del lote.

Abre curso/02/M08/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M08
python3 taller.py ejecutar M08 -- 20 2
python3 taller.py pista M08 --nivel 1
python3 taller.py verificar M08
~~~

## Entradas y salidas
- ['20', '2'] → 44
- ['1', '3'] → 9
- ['9', '0'] → 0

## Comprueba tu razonamiento
Declara que todo artículo de este catálogo sabe cotizarse.

<details><summary>Explicación tras intentarlo</summary>

Primero añade dos rupias por botella y después multiplica por las unidades. La clase acepta el contrato Cotizable. Al ser abstracta puede dejar el cálculo específico en manos de sus subclases.

[Solución de referencia](solucion/Main.java)
</details>
