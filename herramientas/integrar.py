"""Prepara un cambio cada vez en la misma copia, sin tocar la referencia."""
from pathlib import Path
import shutil,json
root=Path(__file__).resolve().parents[1]
ref=root/'proyecto-integrador'
# Puntos de integración de la referencia inmutable 10.36.48.
etapas="""Main 13 Salta las cajas vacías antes de actualizar el inventario
ItemCatalogo 7 Calcula el coste de todas las unidades con detección de desbordamiento
ProductoRepository 28 Delega la consulta de fichas al repositorio y devuelve solo las que tengan stock positivo
ProductoController 36 Devuelve 201 con la ubicación de la ficha y su representación
BazarConfig 54 Convierte la fila persistida al objeto de dominio
Pase 89 Entrega el pase sin permitir almacenamiento en caché
app.ts 27 Conecta el listado de productos al servidor con tipos explícitos
Feria 65 Descuenta el lote una sola vez dentro de la sección crítica
HyruleApp 12 Activa la autoconfiguración y el escaneo de componentes
HyruleApp 15 Arranca el contexto desde el método principal
ProductoController 29 Traduce Optional a 200 o 404
BazarConfig 47 Añade control optimista de versiones a la fila
Feria 29 Registra las propiedades tipadas de los límites del mercado
BazarConfig 25 Proporciona el adaptador persistente cuando corresponda
ProductoController 13 Convierte el formulario a producto normalizando el nombre
Feria 42 Transforma cada turno y etiqueta el flujo para el diagnóstico
Pricing 22 Rechaza precios unitarios no positivos y comprueba PricingTest
Pase 60 Asegura que los pases funcionen sin sesión de servidor
HyruleApp 48 Publica el recurso del arco y comprueba la ruta en el JAR
Feria 38 Delega el cálculo con los límites inyectados y depura una entrada
Feria 21 Limita la admisión a la capacidad combinada
Feria 22 Calcula los aciertos enteros por segundo
Feria 23 Respeta el presupuesto del almacén al enviar fallos de caché
Relevo 52 Declara ventas.v1 con dos particiones y una réplica local
Feria 24 Conserva la demanda y devuelve el balance de pendientes
Caravana 65 Descuenta existencias dentro de la transacción de venta
Pase 80 Rechaza solicitudes sin nombre o clave
Metrics 14 Escucha el evento solo al confirmar la transacción
Orders 59 Recupera el recibo anterior en un reintento idéntico
Caravana 69 Devuelve el comprobante de la transacción local
Rutas 38 Convierte las paradas del registro Neo4j en una lista de nombres
Caravana 104 Reconstruye el trayecto almacenado en Redis
Recibos 32 Inserta el documento y devuelve el estado de creación
Puerta 25 Conserva Host y añade la cabecera de la tienda al enrutar
Relevo 61 Publica con clave estable y espera confirmación hasta ocho segundos
Despacho 37 Comprueba la confirmación del broker antes de aceptar la tarea
Caravana 80 Espera diez segundos y deja pasar una solicitud de prueba""".splitlines()
extras="""Wallet 9 Consulta el saldo sin modificarlo
HyruleApp 52 Obtén el precio de la poción del servicio inyectado
ItemCatalogo 21 Suma dos rupias al precio base con control de desbordamiento
ProductoRepository 18 Busca por ID sin exponer la colección interna
ProductoController 35 Detecta los conflictos de creación
BazarConfig 46 Declara la identidad persistente del artículo
Pase 65 Configura el servidor de recursos con JWT
QuoteApi 22 Inyecta el catálogo al construir el servicio de precios
Orders 64 Distingue un alta de la repetición de una orden
Pricing 26 Devuelve una cotización con artículo, unidades y total""".splitlines()
mapa=dict(enumerate(etapas,1))|dict(enumerate(extras,40))
def datos(n):
    nombre,pos,tarea=mapa[n].split(' ',2)
    name=nombre if '.' in nombre else nombre+'.java'
    p=next(p for p in ref.rglob(name) if 'src' in p.parts and 'node_modules' not in p.parts and 'target' not in p.parts)
    return p.relative_to(ref),int(pos),tarea
def abrir(n):
    dest=root/'aprendiz-hyrule'
    if n not in mapa:raise ValueError('Consulta el desafío en el README del capítulo.')
    if not dest.exists():
        shutil.copytree(ref,dest,ignore=shutil.ignore_patterns('target','node_modules','dist','.angular','.env','.git','__pycache__'))
        compose=dest/'compose.yaml'
        compose.write_text(compose.read_text().replace('name: academia-referencia49','name: academia-aprendiz49',1))
    path,num,tarea=datos(n)
    f=dest/path
    lines=f.read_text().splitlines(True)
    base=(ref/path).read_text().splitlines(True)
    if len(lines)!=len(base) or lines[num-1]!=base[num-1]:
        raise ValueError('Se conservó tu edición. Compara '+str(f)+' con la referencia.')
    lines[num-1]='    // TODO '+str(n)+' · '+tarea+'\n'
    f.write_text(''.join(lines))
    print(f,'línea',num,tarea)
    print('Consulta curso/%02d/README.md para validar y comparar.'%n)
