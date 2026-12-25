# M12 · La manzana de Hatelia
Rancho Lon Lon · Inicial · 16 min · 10.36.49

La fruta recibe una rebaja de tres rupias. El contrato de Producto exige un precio positivo. La implementación debe respetarlo incluso para una fruta muy barata.

## Ensayo guiado
Precio doble = base -> base*2; // doble.calcular(6) vale 12

## Encargo
Aplica a fruta una rebaja de 3, con mínimo 1. La bebida incluye depósito de 2.

Abre curso/02/M12/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M12
python3 taller.py ejecutar M12 -- fruta 10
python3 taller.py pista M12 --nivel 1
python3 taller.py verificar M12
~~~

## Entradas y salidas
- ['fruta', '10'] → 7
- ['fruta', '2'] → 1
- ['bebida', '20'] → 22

## Comprueba tu razonamiento
Selecciona la función que mantiene el mínimo de una rupia.

<details><summary>Explicación tras intentarlo</summary>

Ambas funciones cumplen el mismo contrato. El mínimo limita la rebaja. La manzana de 10 cuesta 7. Una fruta que antes costaba 2 conserva el mínimo de una rupia.

[Solución de referencia](solucion/Main.java)
</details>
