"""Crea un taller independiente. No escribe en la tienda de referencia."""
from pathlib import Path
import shutil, subprocess, sys
base=Path(__file__).resolve().parent
destino=base.parent/'aprendiz-hyrule'
if destino.exists():
    sys.exit('Ya existe aprendiz-hyrule. Se conservan tus cambios.')
cambios={
    'Puerta.java':('.setResponseHeader("X-Hyrule-Gateway","tienda")',
        ' /* TODO R01 añade el sello de tienda a la respuesta */'),
    'Relevo.java':('kafka.send("ventas.v1",s.id,json.writeValueAsString(venta)).get(8,TimeUnit.SECONDS);',
        '// TODO R04 publica la venta y espera su confirmación antes de marcarla.\n                if (Thread.interrupted()) throw new InterruptedException();\n                if (venta != null) return;'),
    'Despacho.java':('String tarea=evento.key()+":"+evento.partition()+":"+evento.offset();',
        '// TODO R07 arma ID:partición:offset y permite que continúe el envío.\n        String tarea="";\n        if(tarea.isEmpty())throw new IllegalStateException("Falta R07");'),
    'Caravana.java':('pasos=circuito.executeSupplier(()->http.get().uri("http://rutas:8080/rutas/{d}",destino).retrieve().body(String[].class));',
        '// TODO R10 protege únicamente esta consulta al servicio de rutas.\n            pasos=http.get().uri("http://rutas:8080/rutas/{d}",destino).retrieve().body(String[].class);')
}
archivos={}
for raiz in ['gateway/src','despacho/src','src/main']:
    for p in (base/raiz).rglob('*.java'):
        if p.name in cambios:
            antes,despues=cambios[p.name]
            if p.read_text().count(antes)!=1:sys.exit('Parte de una copia original del ZIP.')
            archivos[p.relative_to(base)]=p.read_text().replace(antes,despues)
if len(archivos)!=4:sys.exit('Faltan fuentes originales.')
destino.mkdir()
for nombre in ['gateway','despacho','src','rutas','recibos','mongo','bazar']:
    shutil.copytree(base/nombre,destino/nombre,ignore=shutil.ignore_patterns('.env*','.git','target','node_modules','.angular','dist','__pycache__'))
for nombre in ['Dockerfile','Dockerfile.servicio','.dockerignore','.gitignore','pom.xml','preparar.py','iniciar.py','verificar.py','explorar.py','observar.py','LEEME.md','MISIONES.md','MISIONES-RED.md']:
    shutil.copyfile(base/nombre,destino/nombre)
for ruta,contenido in archivos.items():(destino/ruta).write_text(contenido)
(destino/'compose.yaml').write_text((base/'compose.yaml').read_text().replace('name: feria-hyrule','name: aprendiz-hyrule').replace('PUERTO:-8080','PUERTO:-18673'))
subprocess.run([sys.executable,'preparar.py'],cwd=destino,check=True)
with (destino/'.env').open('a') as f:print('PUERTO=18673',file=f)
print('Entra en',destino,'y completa los cuatro TODO de MISIONES-RED.md.')
