# F20 · Precios de festival
Gremio de mercaderes · Intermedia · 15 min · 10.36.49

Una estrategia permite añadir políticas de descuento sin editar quote. Funciona como un objeto que responde a una sola operación.

## Ensayo guiado
IntUnaryOperator mitad = n -> n/2; // 9 pasa a 4

## Encargo
Crea una estrategia de festival que quite una décima entera del precio.

Abre curso/43/F20/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F20
python3 taller.py ejecutar F20 -- 80
python3 taller.py pista F20 --nivel 1
python3 taller.py verificar F20
~~~

## Entradas y salidas
- ['80'] → 72
- ['19'] → 18
- ['9'] → 9

## Comprueba tu razonamiento
¿Qué total se cobra?

<details><summary>Explicación tras intentarlo</summary>

La división entera descarta la fracción antes de restar. La estrategia recibe 80, descuenta 8 y devuelve 72. El cálculo entero trunca la división.

[Solución de referencia](solucion/Main.java)
</details>
