# M37 · Dos puertas de la misma tienda
Tarrey · Intermedia · 16 min · 10.36.49

El cliente y el servidor usan puertos diferentes. El navegador distingue ambos orígenes y puede consultar permisos antes de enviar JSON o Authorization. Solo se autoriza el origen local elegido.

## Ensayo guiado
cors.setAllowedOrigins(List.of("https://ejemplo.org")); // una entrada

## Encargo
Permite solo el origen local de Angular en 127.0.0.1 y puerto 4200.

Abre curso/07/M37/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M37
python3 taller.py ejecutar M37 -- http://127.0.0.1:4200
python3 taller.py pista M37 --nivel 1
python3 taller.py verificar M37
~~~

## Entradas y salidas
- ['http://127.0.0.1:4200'] → true
- ['http://localhost:4200'] → false
- ['https://127.0.0.1:4200'] → false

## Comprueba tu razonamiento
Indica el puerto del cliente Angular que autorizaste en Pase.java.

<details><summary>Explicación tras intentarlo</summary>

Esquema, servidor y puerto forman el origen. El puerto forma parte del origen. La tienda local debe coincidir en esquema, host y puerto con la lista permitida.

[Solución de referencia](solucion/Main.java)
</details>
