# J34 · WebSocket y reconexión
Tablón de Tarrey · Intermedia · 17 min · 10.36.49

Una conexión bidireccional permite al puesto avisar sin esperar otra petición. Una desconexión puede perder eventos y el cliente necesita recuperar el estado.

## Ensayo guiado
int ultima = 6; // El tablero está en la versión 6
int llega = 9; // Se perdieron las versiones 7 y 8
boolean hueco = llega > ultima + 1; // true, solicita otra instantánea

## Encargo
Recibes versión actual y versiones de mensajes. Ignora duplicados y atrasados. Ante un salto devuelve recargar. Si no hay huecos devuelve la versión final.

Abre curso/15/J34/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J34
python3 taller.py ejecutar J34 -- 10 11 11 12
python3 taller.py pista J34 --nivel 1
python3 taller.py verificar J34
~~~

## Entradas y salidas
- ['10', '11', '11', '12'] → 12
- ['10', '13'] → recargar
- ['7', '5'] → 7
- ['3', '4', '5'] → 5

## Comprueba tu razonamiento
La última versión es 10 y llega la 13. ¿Cómo vuelves a una vista fiable?

<details><summary>Explicación tras intentarlo</summary>

Avanza solo con la siguiente versión. Si falta un mensaje anterior no puedes reconstruir el estado con seguridad.

[Solución de referencia](solucion/Main.java)
</details>
