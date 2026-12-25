# F06 · El puesto de Beedle
La forja de Kakariko · Inicial · 14 min · 10.36.49

Un record agrupa valores y genera métodos de acceso con los nombres de sus componentes. Para leer price se usa price().

## Ensayo guiado
new Item("Sol",8).name() // Sol

## Encargo
Obtén el precio mediante el accesor del registro.

Abre curso/40/F06/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar F06
python3 taller.py ejecutar F06 -- Bow 40
python3 taller.py pista F06 --nivel 1
python3 taller.py verificar F06
~~~

## Entradas y salidas
- ['Bow', '40'] → 40
- ['Apple', '7'] → 7
- ['Shield', '1'] → 1

## Comprueba tu razonamiento
Escribe solo el nombre del método que devuelve 40.

<details><summary>Explicación tras intentarlo</summary>

El accesor generado tiene el nombre del componente. bow.price() devuelve 40. bow.name() devuelve Bow. El registro será útil al enviar datos en la siguiente ruta.

[Solución de referencia](solucion/Main.java)
</details>
