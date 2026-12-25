# D08 · Tiempo de vida
El mapa de Beedle · Avanzada · 15 min · 10.36.49

TTL devuelve la vida restante en segundos. La lectura de la ruta no renueva el plazo. Una clave ausente devuelve −2 y una clave sin vencimiento devuelve −1.

## Ensayo guiado
SET ejemplo:tarifa 7 EX 15 // La copia caduca a los quince segundos
TTL ejemplo:tarifa // Antes de vencer muestra segundos restantes, después devuelve -2

## Encargo
Dada la hora x de escritura y el instante y de lectura en segundos, devuelve el TTL restante de una entrada de 60 segundos o -2 si ya expiró.

Abre curso/32/D08/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar D08
python3 taller.py ejecutar D08 -- 0 59
python3 taller.py pista D08 --nivel 1
python3 taller.py verificar D08
~~~

## Entradas y salidas
- ['0', '59'] → 1
- ['0', '60'] → -2
- ['40', '40'] → 60
- ['15', '100'] → -2

## Comprueba tu razonamiento
Pasado un minuto sin recargar la clave, ¿qué esperas al consultar su TTL?

<details><summary>Explicación tras intentarlo</summary>

Redis representa una clave ausente con -2. Compara la edad con la duración y distingue el instante exacto de caducidad.

[Solución de referencia](solucion/Main.java)
</details>
