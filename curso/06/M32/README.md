# M32 · El permiso del mercado
Desierto Gerudo · Intermedia · 16 min · 10.36.49

Una firma válida identifica al emisor. El permiso decide qué puede hacer el portador. Spring traduce el scope bazar a una autoridad con prefijo SCOPE_.

## Ensayo guiado
List.of("sol").stream().anyMatch("luna"::equals) // false

## Encargo
Autoriza si al menos una autoridad coincide exactamente con SCOPE_bazar.

Abre curso/06/M32/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar M32
python3 taller.py ejecutar M32 -- SCOPE_bazar
python3 taller.py pista M32 --nivel 1
python3 taller.py verificar M32
~~~

## Entradas y salidas
- ['SCOPE_bazar'] → true
- ['bazar'] → false
- ['otro', 'SCOPE_bazar'] → true
- [] → false

## Comprueba tu razonamiento
Exige la autoridad que corresponde al alcance bazar.

<details><summary>Explicación tras intentarlo</summary>

Respeta el prefijo de los permisos y comprueba toda la cadena. Spring convierte el alcance bazar del pase en una autoridad con el prefijo SCOPE_.

[Solución de referencia](solucion/Main.java)
</details>
