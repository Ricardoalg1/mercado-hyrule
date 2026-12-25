import sys,json,re,hashlib,shlex,traceback
from pathlib import Path
from concurrent.futures import ThreadPoolExecutor
sys.path.insert(0,str(Path(__file__).resolve().parents[1]))
from taller import *
cache=ROOT/'.taller/validado'
cache.mkdir(exist_ok=True,parents=True)
rows=catalogo()
if any(m.get('maven') for m in rows):deps()
def probar(m):
    k=m['id']
    msgs=[]
    try:
        d=ROOT/m['ruta']
        folder=d.parent.parent
        assert d.is_file() and (folder/'README.md').is_file() and m['teoria'].strip()
        assert (folder/'solucion'/d.name).read_text()==m['solucion']
        assert leer(folder/'pruebas/casos.json')==m['pruebas'] and len(m['pruebas'])>=2
        assert m['version']==VERSION and len(m['pistas'])==3
        assert all(shlex.split(c)[:4]==['python3','taller.py',act,k] for c,act in zip(m['comandos'],['ejecutar','ejecutar','verificar']))
        fingerprint=hashlib.sha256((json.dumps(m)+d.read_text()+(ROOT/'taller.py').read_text()).encode()).hexdigest()
        marca=cache/fingerprint
        if marca.exists() and '--todo' not in sys.argv:return True
        assert not evaluar(m,emit=msgs.append) and 'pendiente' in msgs[0]
        msgs.clear()
        assert evaluar(m,ref=True,emit=msgs.append)
        marca.touch()
        print(k,'OK',flush=True)
        return True
    except Exception:
        print(k,'FALLO',*msgs,traceback.format_exc()[-350:],flush=True)
        return False
with ThreadPoolExecutor(6) as pool:ok=sum(pool.map(probar,rows))
print(ok,'/',len(rows))
sys.exit(ok!=len(rows))
