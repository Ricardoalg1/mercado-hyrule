# P06 · Dependencias del puesto
Ciudadela · Avanzada · 23 min · 10.36.49

Un contenedor administra objetos llamados beans. Inyectar un proveedor por constructor aísla la operación del detalle de configuración. Con un único constructor, Spring selecciona automáticamente los argumentos por tipo.

## Ensayo guiado
record Vista(String zona) {}
new Vista("Orni") recibe la dependencia al construirse.

## Encargo
Registra la tarifa y el puesto en el contexto Spring, actualízalo y calcula tarifa x por y unidades usando el bean Puesto.

Abre curso/81/P06/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar P06
python3 taller.py ejecutar P06 -- 3 5
python3 taller.py pista P06 --nivel 1
python3 taller.py verificar P06
~~~

## Entradas y salidas
- ['3', '5'] → 15
- ['7', '0'] → 0
- ['8', '4'] → 32
- ['16', '2'] → 32

## Comprueba tu razonamiento
¿Cómo sustituyes un proveedor en una prueba aislada?

<details><summary>Explicación tras intentarlo</summary>

Registra ambas definiciones antes de refrescar el contexto. El contenedor resuelve la tarifa requerida por el constructor.

[Solución de referencia](solucion/Main.java)
</details>
