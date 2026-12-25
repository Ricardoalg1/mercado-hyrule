# F23 · El proveedor intercambiable
Gremio de mercaderes · Intermedia · 18 min · 10.36.49

Pricing depende de contratos. La aplicación decide si los precios llegan de una base o de una función local.

## Ensayo guiado
Catalogo gratis = nombre -> 0;

## Encargo
Configura una fuente de precios fija a partir del primer argumento. Cotiza b unidades.

Abre curso/43/F23/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F23
python3 taller.py ejecutar F23 -- 40 2
python3 taller.py pista F23 --nivel 1
python3 taller.py verificar F23
~~~

## Entradas y salidas
- ['40', '2'] → 80
- ['5', '3'] → 15
- ['9', '1'] → 9

## Comprueba tu razonamiento
¿Qué permite ejecutar la prueba sin Spring?

<details><summary>Explicación tras intentarlo</summary>

El servicio pide una función y desconoce el origen de datos. Las dependencias explícitas permiten sustituir infraestructura por funciones de prueba.

[Solución de referencia](solucion/Main.java)
</details>
