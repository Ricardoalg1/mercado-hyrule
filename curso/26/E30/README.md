# E30 · Sagas
Red de aldeas · Avanzada · 19 min · 10.36.49

Una saga combina transacciones locales y compensaciones. Un cobro rechazado después de apartar el elixir requiere liberar la reserva.

## Ensayo guiado
int libres = 6; // Inventario inicial
libres -= 2; // La reserva deja cuatro
libres += 2; // Un rechazo definitivo devuelve las dos unidades una sola vez

## Encargo
Simula una saga de reservas unitarias. Con stock inicial x y eventos +id para reservar o -id para compensar, libera únicamente reservas activas. Imprime stock.

Abre curso/26/E30/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar E30
python3 taller.py ejecutar E30 -- 1 +A -A -A
python3 taller.py pista E30 --nivel 1
python3 taller.py verificar E30
~~~

## Entradas y salidas
- ['1', '+A', '-A', '-A'] → 1
- ['2', '+A', '+A'] → 1
- ['0', '+A', '-A'] → 0
- ['3', '+A', '+B', '-A'] → 2

## Comprueba tu razonamiento
Si el pago falla de manera definitiva, ¿qué acción compensa el apartado?

<details><summary>Explicación tras intentarlo</summary>

La retirada de una reserva activa indica que corresponde devolver una unidad. La segunda compensación no encuentra reserva.

[Solución de referencia](solucion/Main.java)
</details>
