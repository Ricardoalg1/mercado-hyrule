# M06 · El último frasco
Kakariko · Inicial · 17 min · 10.36.49

Un record mantiene los componentes privados y ofrece accesores. Su constructor compacto valida antes de almacenar. Agotar una mercancía es válido. Deber existencias viola la regla.

## Ensayo guiado
if (precio <= 0) throw new IllegalArgumentException(); // precio estrictamente positivo

## Encargo
Impide crear una ficha con existencias negativas. Acepta cero y devuelve el stock válido.

Abre curso/01/M06/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M06
python3 taller.py ejecutar M06 -- 0
python3 taller.py pista M06 --nivel 1
python3 taller.py verificar M06
~~~

## Entradas y salidas
- ['0'] → 0
- ['-1'] → inválido
- ['5'] → 5

## Comprueba tu razonamiento
Escribe el operador que rechaza las existencias negativas y permite cero.

<details><summary>Explicación tras intentarlo</summary>

Un constructor compacto puede rechazar valores antes de que se asigne el campo. Cero significa que se agotaron las existencias. Si usaras menor o igual, no podrías conservar esa ficha en el catálogo.

[Solución de referencia](solucion/Main.java)
</details>
