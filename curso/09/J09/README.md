# J09 · Autoconfiguración condicional
Forja de Goron · Intermedia · 21 min · 10.36.49

Boot considera el classpath, las propiedades y los beans ya definidos. Un valor predeterminado puede retirarse al encontrar una implementación propia.

## Ensayo guiado
var equipo = new HashMap<String,String>(); // Sin configuración previa
equipo.putIfAbsent("botas","nieve"); // Crea el valor por defecto
equipo.putIfAbsent("botas","lluvia"); // Se conservan las botas de nieve

## Encargo
Registra un proveedor predeterminado con nombre Hyrule solo cuando no exista uno personalizado. Imprime el proveedor efectivo.

Abre curso/09/J09/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J09
python3 taller.py ejecutar J09 -- auto
python3 taller.py pista J09 --nivel 1
python3 taller.py verificar J09
~~~

## Entradas y salidas
- ['auto'] → Hyrule
- ['Zora'] → Zora
- ['Tarrey'] → Tarrey
- ['Orni'] → Orni

## Comprueba tu razonamiento
¿Qué condición describe un adaptador por defecto solo si falta otro?

<details><summary>Explicación tras intentarlo</summary>

Consulta el registro por tipo antes de proporcionar el valor de respaldo. Es la política que modela ConditionalOnMissingBean.

[Solución de referencia](solucion/Main.java)
</details>
