"""Prueba el mercado de esta copia con datos de laboratorio y una clave de venta nueva."""
from pathlib import Path
import json, os, sys, time, uuid, subprocess, concurrent.futures
from urllib.request import Request, urlopen
from urllib.error import HTTPError
os.chdir(Path(__file__).resolve().parent)
config=dict(line.split('=',1) for line in Path('.env').read_text().splitlines() if '=' in line)
base='http://127.0.0.1:'+str(int(os.environ.get('PUERTO',config.get('PUERTO','8080'))))
def compose(*args):
    return subprocess.check_output(['docker','compose',*args],text=True).strip()
def redis(*args):
    return compose('exec','-T','redis','sh','-c','REDISCLI_AUTH="$REDIS_PASSWORD" redis-cli "$@"','redis',*args)
token=''
def api(path,body=None,expected=(200,),method=None):
    headers={'Content-Type':'application/json'}
    if token:headers['Authorization']='Bearer '+token
    req=Request(base+path,headers=headers,data=json.dumps(body).encode() if body else None,method=method)
    try:
        with urlopen(req,timeout=10) as r:
            code=r.status
            raw=r.read()
    except HTTPError as err:
        code,raw=err.code,err.read()
    if code not in expected:raise RuntimeError(f'{path} respondió {code}. Se esperaba {expected}')
    return json.loads(raw) if raw and code<300 else None
def exigir(ok,msg):
    if not ok:raise RuntimeError(msg)
def esperar(id):
    for _ in range(40):
        doc=api('/productos/caravana/recibos/'+id,expected=(200,202,503))
        if doc:return doc
        time.sleep(1)
    raise RuntimeError('El comprobante no llegó a MongoDB a tiempo')

api('/productos/caravana/rutas/Tarrey',expected=(401,))
token=api('/pases',{'nombre':'traveler','clave':os.environ.get('LAB_PASSWORD',config['LAB_PASSWORD'])})['token']
print('Acceso sin pase rechazado y sesión local iniciada')
ruta='/productos/caravana/rutas/'
redis('DEL','ruta:v1:Tarrey')
a=api(ruta+'Tarrey')
exigir(a['origen']=='Neo4j' and a['paradas']==['Kakariko','Hatelia','Tarrey'],'Ruta incorrecta')
b=api(ruta+'Tarrey')
ttl=int(redis('TTL','ruta:v1:Tarrey'))
exigir(b['origen']=='Redis' and 0<ttl<=60,'Falta la caché temporal')
api(ruta+'Desconocida',expected=(404,))
print('Neo4j y Redis · dos tramos, segundo acceso en caché, TTL',ttl)
def producto(stock):
    return api('/productos',dict(id=uuid.uuid4().int%1000000000+100,nombre='Elixir de prueba',precio=16,stock=stock),expected=(201,))
def pedido(p,n):
    return dict(id=str(uuid.uuid4()),producto=p['id'],unidades=n,destino='Tarrey')
def stock(p):
    return api('/productos/'+str(p['id']))['stock']
url='/productos/caravana/pedidos'
p=producto(3)
orden=pedido(p,2)
venta=api(url,orden)
exigir(venta['total']==32 and api(url,orden)==venta and stock(p)==1,'Reintento incorrecto')
api(url,{**orden,'unidades':1},expected=(409,))
api(url,pedido(p,2),expected=(409,))
api(url,pedido(p,0),expected=(400,))
api('/productos/'+str(p['id']),{**p,'precio':20,'stock':1},method='PUT')
exigir(esperar(orden['id'])==venta,'El recibo debe conservar las 32 rupias y la ruta')
print('MongoDB · recibo histórico íntegro, venta repetida sin doble descuento')
p=producto(1)
with concurrent.futures.ThreadPoolExecutor(2) as pool:
    results=list(pool.map(lambda _:api(url,pedido(p,1),expected=(200,409)),range(2)))
exigir(sum(x is not None for x in results)==1 and stock(p)==0,'Venta concurrente incorrecta')
print('Concurrencia · una venta del último frasco')
if '--fallos' in sys.argv:
    try:
        compose('stop','recibos')
        p=producto(2)
        orden=pedido(p,1)
        venta=api(url,orden)
        time.sleep(3)
        api('/productos/caravana/recibos/'+orden['id'],expected=(202,))
        exigir(api(url,orden)==venta and stock(p)==1,'Fallo de idempotencia')
    finally:
        compose('start','recibos')
    exigir(esperar(orden['id'])==venta,'No llegó el comprobante pendiente')
    print('Entrega pendiente recuperada tras reiniciar el microservicio')
    try:
        compose('stop','redis')
        exigir(api(ruta+'Akkala')['origen']=='Neo4j','Debe funcionar sin caché')
    finally:
        compose('start','redis')
    print('Lectura directa con Redis detenido')
print('Pruebas superadas en',base)
