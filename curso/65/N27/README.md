# N27 · Git y revisión en GitHub
Ciudadela · Avanzada · 14 min · 10.36.49

Git almacena el historial como commits y GitHub permite revisar una propuesta antes de fusionarla. En git status --porcelain la primera columna refleja el índice y la segunda el directorio de trabajo. Un archivo puede tener ambos tipos de cambio.

## Ensayo guiado
A. representa un alta preparada. .D representa una eliminación pendiente.

## Encargo
Interpreta pares de caracteres de estado sustituyendo espacios por puntos. Cuenta cambios preparados M, A o D de la primera columna.

Abre curso/65/N27/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar N27
python3 taller.py ejecutar N27 -- M. .M A. '??'
python3 taller.py pista N27 --nivel 1
python3 taller.py verificar N27
~~~

## Entradas y salidas
- ['M.', '.M', 'A.', '??'] → 2
- ['MM', 'D.'] → 2
- ['??'] → 0
- [] → 0

## Comprueba tu razonamiento
¿Qué resultado cumple el contrato para ['M.', '.M', 'A.', '??']?

<details><summary>Explicación tras intentarlo</summary>

Un archivo no rastreado no entra en un commit hasta añadirlo al índice. Git almacena el historial como commits y GitHub permite revisar una propuesta antes de fusionarla. En git status --porcelain la primera columna refleja el índice y la segunda el directorio de trabajo. Un archivo puede tener ambos tipos de cambio.

[Solución de referencia](solucion/Main.java)
</details>
