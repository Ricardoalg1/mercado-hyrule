# J33 · Mensajes del mercado
Tablón de Tarrey · Intermedia · 13 min · 10.36.49

STOMP aporta destinos y suscripciones sobre WebSocket. El servidor decide quién puede enviar comandos o recibir mensajes privados.

## Ensayo guiado
record Aviso(String zona,int plazas) {} // Solo campos públicos
var aviso = new Aviso("Lago",4); // El canal recibe zona y plazas, sin datos de la cuenta

## Encargo
Construye un aviso público con el artículo y el stock en formato artículo=stock. El tercer argumento, la cuenta, es privado.

Abre curso/15/J33/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J33
python3 taller.py ejecutar J33 -- arco 2 Link
python3 taller.py pista J33 --nivel 1
python3 taller.py verificar J33
~~~

## Entradas y salidas
- ['arco', '2', 'Link'] → arco=2
- ['leche', '0', 'Impa'] → leche=0
- ['sal', '10', 'Zelda'] → sal=10
- ['arco', '4', 'Zora'] → arco=4

## Comprueba tu razonamiento
¿Dónde publica el navegador una orden para que pase por el controlador con prefijo /app?

<details><summary>Explicación tras intentarlo</summary>

Una lista explícita de campos públicos impide que los datos nuevos del comando privado terminen publicados.

[Solución de referencia](solucion/Main.java)
</details>
