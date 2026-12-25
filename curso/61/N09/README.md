# N09 · Calendario y fechas
Bosque Kolog · Intermedia · 14 min · 10.36.49

LocalDate representa un día sin zona horaria. La suma de días respeta el calendario y los años bisiestos. Para registrar un instante global utiliza Instant.

## Ensayo guiado
LocalDate.of(2024,4,30).plusDays(1) // 2024-05-01

## Encargo
Suma al día ISO de salida los días de viaje recibidos.

Abre curso/61/N09/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N09
python3 taller.py ejecutar N09 -- 2024-02-28 1
python3 taller.py pista N09 --nivel 1
python3 taller.py verificar N09
~~~

## Entradas y salidas
- ['2024-02-28', '1'] → 2024-02-29
- ['2025-12-31', '1'] → 2026-01-01
- ['2025-03-01', '-1'] → 2025-02-28

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['2024-02-28', '1']?

<details><summary>Explicación tras intentarlo</summary>

Evita sumar manualmente al día del mes, pues su longitud varía. LocalDate representa un día sin zona horaria. La suma de días respeta el calendario y los años bisiestos. Para registrar un instante global utiliza Instant.

[Solución de referencia](solucion/Main.java)
</details>
