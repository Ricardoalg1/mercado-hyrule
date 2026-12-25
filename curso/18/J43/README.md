# J43 · Filtros y firewall
Puertas de Gerudo · Avanzada · 16 min · 10.36.49

FilterChainProxy aplica el firewall HTTP y selecciona la primera cadena de seguridad compatible. El orden importa si una ruta coincide con varias reglas.

## Ensayo guiado
var rutas = new org.springframework.util.AntPathMatcher(); // Interpreta patrones de ruta
boolean entra = rutas.match("/aldeas/*","/aldeas/zora"); // true, un segmento tras aldeas

## Encargo
Evalúa el patrón Spring /productos/** contra una ruta. Devuelve si la cadena de productos la atenderá.

Abre curso/18/J43/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J43
python3 taller.py ejecutar J43 -- /productos
python3 taller.py pista J43 --nivel 1
python3 taller.py verificar J43
~~~

## Entradas y salidas
- ['/productos'] → true
- ['/productos/73'] → true
- ['/productosX'] → false
- ['/pases'] → false

## Comprueba tu razonamiento
¿Qué protege /productos/feria en este laboratorio?

<details><summary>Explicación tras intentarlo</summary>

Una coincidencia de ruta decide qué cadena se aplica. La autorización se evalúa después.

[Solución de referencia](solucion/Main.java)
</details>
