# J24 · El cliente de un tercero
Torre de Akkala · Intermedia · 16 min · 10.36.49

Un objeto ajeno al proyecto puede exponer propiedades mediante setters. Un método Bean anotado con ConfigurationProperties permite configurarlo sin editar su clase.

## Ensayo guiado
var pausa = java.time.Duration.ofSeconds(3); // Intervalo de tres segundos
long ms = pausa.toMillis(); // Equivale a 3000 milisegundos

## Encargo
Convierte la duración de configuración de un cliente a milisegundos con DurationStyle.

Abre curso/13/J24/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J24
python3 taller.py ejecutar J24 -- 2s
python3 taller.py pista J24 --nivel 1
python3 taller.py verificar J24
~~~

## Entradas y salidas
- ['2s'] → 2000
- ['1m'] → 60000
- ['45ms'] → 45
- ['0s'] → 0

## Comprueba tu razonamiento
¿Dónde enlazas el prefijo del cliente de envíos?

<details><summary>Explicación tras intentarlo</summary>

La unidad cambia el factor de conversión. Spring acepta duraciones simples y formatos ISO. Usa un tipo de duración en vez de cortar el último carácter.

[Solución de referencia](solucion/Main.java)
</details>
