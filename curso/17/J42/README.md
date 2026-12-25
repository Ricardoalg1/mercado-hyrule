# J42 · Integración completa
Sala de desafíos · Avanzada · 17 min · 10.36.49

SpringBootTest carga la aplicación. Con AutoConfigureMockMvc puedes recorrer filtros y controladores sin abrir un socket real. RANDOM_PORT permite probar HTTP sobre un puerto efímero.

## Ensayo guiado
boolean reconocido = true, autorizado = false; // Conozco al viajero, le falta permiso
int estado = !reconocido ? 401 : (autorizado ? 200 : 403); // Llega al control de permisos y obtiene 403

## Encargo
Aplica primero la comprobación del pase (si/no) y luego valida el porcentaje y. Muestra 401, 400 o 200.

Abre curso/17/J42/ejercicio/Main.java desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
python3 taller.py ejecutar J42
python3 taller.py ejecutar J42 -- no 101
python3 taller.py pista J42 --nivel 1
python3 taller.py verificar J42
~~~

## Entradas y salidas
- ['no', '101'] → 401
- ['si', '101'] → 400
- ['si', '100'] → 200
- ['no', '30'] → 401

## Comprueba tu razonamiento
¿Qué cubre feriaProtegida en BazarTest?

<details><summary>Explicación tras intentarlo</summary>

La seguridad precede al controlador. Un pase ausente impide distinguir errores del cuerpo.

[Solución de referencia](solucion/Main.java)
</details>
