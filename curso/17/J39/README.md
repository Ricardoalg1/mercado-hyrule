# J39 · Reglas puras
Sala de desafíos · Avanzada · 19 min · 10.36.49

Una prueba unitaria instancia el objeto con entradas controladas. Un reloj o repositorio inyectable evita depender del tiempo real o la red.

## Ensayo guiado
int total = 15, entregadas = 9; // Datos de una jornada
int quedan = total - entregadas; // Faltan 6
org.junit.jupiter.api.Assertions.assertEquals(total,quedan+entregadas); // Verifica conservación

## Encargo
Calcula pendientes para demanda x y puestos y de 80. Usa JUnit para afirmar que atendidas y pendientes conservan toda la demanda.

Abre curso/17/J39/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J39
python3 taller.py ejecutar J39 -- 60 0
python3 taller.py pista J39 --nivel 1
python3 taller.py verificar J39
~~~

## Entradas y salidas
- ['60', '0'] → 60
- ['240', '3'] → 0
- ['241', '3'] → 1
- ['0', '0'] → 0

## Comprueba tu razonamiento
¿Qué necesita cuello para calcular la capacidad?

<details><summary>Explicación tras intentarlo</summary>

Aísla una regla sin red ni contenedor. Una propiedad debe cumplirse tanto en el límite como en el caso habitual.

[Solución de referencia](solucion/Main.java)
</details>
