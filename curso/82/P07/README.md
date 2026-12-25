# P07 · Etiquetas del puesto
Tarrey · Avanzada · 13 min · 10.36.49

HTML describe contenido. CSS selecciona elementos y les asigna estilos. TypeScript puede crear la representación a partir de datos validados. En Angular, una plantilla enlaza clases mediante [class.agotado] y evita insertar HTML de usuario.

## Ensayo guiado
const aviso = true;
Con [class.aviso]="aviso" Angular añade la clase aviso.

## Encargo
Dado el stock como entero no negativo, genera una etiqueta span de clase agotado para cero o disponible para valores mayores con el stock como contenido.

Abre curso/82/P07/ejercicio/main.ts desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar P07
python3 taller.py ejecutar P07 -- 0
python3 taller.py pista P07 --nivel 1
python3 taller.py verificar P07
~~~

## Entradas y salidas
- ['0'] → <span class="agotado">0</span>
- ['1'] → <span class="disponible">1</span>
- ['12'] → <span class="disponible">12</span>

## Comprueba tu razonamiento
¿Qué selector apunta a una clase CSS?

<details><summary>Explicación tras intentarlo</summary>

La función calcula primero la clase y luego interpola un número ya convertido. La plantilla debe tratar toda cadena externa como dato.

[Solución de referencia](solucion/main.ts)
</details>
