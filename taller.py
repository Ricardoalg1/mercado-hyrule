"""Academia de Hyrule. Python 3.10+, sin paquetes externos."""
from pathlib import Path
import json, re, sys, subprocess as sp, shutil, os, time, tempfile, random, argparse
from functools import lru_cache
ROOT=Path(__file__).resolve().parent
VERSION='10.36.49'
ARCHIVO=ROOT/'progreso.json'
def leer(p):
    return json.loads(p.read_text(encoding='utf8'))
def guardar(p,obj):
    with tempfile.NamedTemporaryFile(mode='w',dir=p.parent,delete=False,encoding='utf8') as f:
        json.dump(obj,f,ensure_ascii=False,indent=2)
    os.replace(f.name,p)
def catalogo():
    c=leer(ROOT/'curso.json')
    if c['version']!=VERSION:raise ValueError('Actualiza el taller completo a '+VERSION)
    return c['misiones']
def progreso():
    return leer(ARCHIVO) if ARCHIVO.exists() else dict(version=VERSION,misiones={})
def marcar(k,**datos):
    p=progreso()
    if p['version']!=VERSION:raise ValueError('Revisa la versión de progreso.json')
    p['misiones'].setdefault(k,{}).update(datos,fecha=int(time.time()*1000))
    guardar(ARCHIVO,p)
def importar(file,ids):
    p=progreso()
    q=leer(Path(file))
    if q.get('version')!=VERSION or not isinstance(q.get('misiones'),dict):raise ValueError('Versión o formato incorrecto')
    for k,d in q['misiones'].items():
        if k not in ids or not isinstance(d,dict):continue
        old=p['misiones'].setdefault(k,{})
        if type(d.get('fecha'))!=int or d['fecha']>time.time()*1000+300000:continue
        if d['fecha']>=old.get('fecha',0):
            old.update({a:d[a] for a in 'teoria practica fallo superada solucion completa dominada'.split() if type(d.get(a))==bool},fecha=d['fecha'])
    guardar(ARCHIVO,p)
def run(cmd,carpeta,t=15):
    return sp.run(cmd,cwd=carpeta,capture_output=True,text=True,timeout=t,stdin=sp.DEVNULL)
@lru_cache
def node():
    for n in dict.fromkeys([shutil.which('node'),'/opt/homebrew/bin/node','/usr/local/bin/node']):
        if n and Path(n).exists():
            v=tuple(map(int,run([n,'-v'],ROOT).stdout.strip()[1:].split('.')))
            if v[0]>=26 or v[0]==24 and v>=(24,15,0) or v[0]==22 and v>=(22,22,3):return n
    raise ValueError('Instala Node 22.22.3+, 24.15+ o 26 para el bazar.')
@lru_cache
def deps():
    cache=ROOT/'.taller'
    cache.mkdir(exist_ok=True)
    cp=cache/'classpath'
    ref=ROOT/'proyecto-integrador'
    if not cp.exists() or cp.stat().st_mtime<(ref/'pom.xml').stat().st_mtime or not all(Path(p).exists() for p in cp.read_text().strip().split(os.pathsep)):
        r=run(['mvn','-B','dependency:build-classpath','-Dmdep.outputFile='+str(cp)],ref,360)
        if r.returncode:raise ValueError('Maven no pudo preparar las bibliotecas. Revisa la conexión y el JDK.\n'+r.stdout[-600:])
    return cp.read_text().strip()
def evaluar(m,entrada=None,ref=False,emit=print):
    fuente=ROOT/m['ruta']
    carpeta=fuente.parent.parent
    if ref:fuente=carpeta/'solucion'/fuente.name
    k=m['id']
    casos=leer(carpeta/'pruebas/casos.json')
    src=fuente.read_text()
    base=m['inicial']
    line=next((i for i,s in enumerate(base.splitlines(),1) if 'TODO' in s),1)
    def fallo(msg,detalle='',i=line):
        num=re.search(r'(?:Main\.java|main\.ts):(\d+)',detalle)
        emit(f"✗ {fuente.relative_to(ROOT)} · línea {num[1] if num else i} · {msg}\n{detalle[:480]}\nPista · {m['pistas'][0]}")
        return False
    if src.strip()==base.strip() or 'throw new UnsupportedOperationException("Pendiente")' in src:
        return fallo('Ejercicio pendiente. Sustituye el TODO y guarda el archivo.',m['objetivo'])
    check=entrada is None
    limpio=re.sub(r'/\*.*?\*/|//[^\n]*','',src,flags=re.S)
    if check and m.get('patron') and not re.search(m['patron'],src if k=='N30' else limpio,re.S):
        return fallo('Revisa la técnica que pide la misión.',m['objetivo'])
    if check and k=='M03':
        src,n=re.subn(r'\bstock\s*\+=\s*caja\s*;',r'{System.err.println("VISITA:"+caja); stock += caja;}',src)
        if n!=1:return fallo('Conserva la suma original una sola vez.')
        cajas=[random.randrange(1,31),0,random.randrange(1,31),0]
        casos.append([list(map(str,cajas)),str(sum(cajas))])
    if not check:casos=[[entrada,None]]
    with tempfile.TemporaryDirectory() as d:
        p=Path(d)/fuente.name
        p.write_text(src)
        if p.suffix=='.java':
            cp=d+(os.pathsep+deps() if m.get('maven') else '')
            r=run(['javac','-proc:none','-encoding','UTF-8','--release','21','-cp',cp,p.name],d,40)
            if r.returncode:
                tip='Revisa tipos, nombres, llaves y punto y coma.'
                if 'integer number too large' in r.stderr:tip='El literal entero supera el rango de int. Revisa su sufijo.'
                return fallo('Error de compilación. '+tip,r.stderr)
            cmd=['java','-Xmx192m','-cp',cp,'Main']
            if check:emit('✓ Compilación correcta')
        elif p.suffix=='.ts':cmd=[node(),'--experimental-strip-types',p.name]
        else:raise ValueError('Tecnología sin configurar')
        ok=0
        for args,esperado in casos:
            args=list(map(str,args))
            try:r=run(cmd+args,d)
            except sp.TimeoutExpired:return fallo('Tiempo agotado. Comprueba que el bucle avance.',str(args))
            if r.returncode:return fallo('Error al ejecutar. Revisa argumentos y límites. Entrada '+str(args),r.stderr)
            out=r.stdout.strip()
            if not check:
                emit(out)
                return True
            if m.get('maven') and out:out=out.splitlines()[-1]
            visitas=k!='M03' or re.findall('VISITA:(-?[0-9]+)',r.stderr)==[a for a in args if int(a)]
            if out==str(esperado) and visitas:
                ok+=1
                emit(f'✓ {args} → {out}')
            else:
                fallo(f'Entrada {args} · esperado {esperado!s} · obtenido {out[:120]!r}', '' if visitas else 'Procesaste cajas equivocadas. Revisa el salto antes de sumar.')
        emit(f'Pruebas superadas · {ok}/{len(casos)}')
        return ok==len(casos)
def main(args):
    if args and args[0].isdigit():args=['verificar','--capitulo',args[0]]
    custom=None
    if '--' in args:
        i=args.index('--')
        args,custom=args[:i],args[i+1:]
    p=argparse.ArgumentParser(description='Academia '+VERSION+' · ejecutar M03 -- 2 0 3 · verificar M03 | --capitulo 1 | --todo')
    p.add_argument('accion',nargs='?',default='ayuda',choices='ayuda listar info ejecutar verificar progreso pista solucion reiniciar diagnostico importar evaluar integrar'.split())
    p.add_argument('id',nargs='?')
    p.add_argument('--capitulo',type=int)
    p.add_argument('--todo',action='store_true')
    p.add_argument('--nivel',type=int,choices=[1,2,3],default=1)
    a=p.parse_args(args)
    act=a.accion
    if act=='ayuda':p.print_help();return 0
    rows=catalogo()
    ids={m['id']:m for m in rows}
    if act=='integrar':
        from herramientas.integrar import abrir
        abrir(int(a.id or 0))
        return 0
    if act=='diagnostico':
        print('Taller',VERSION,'· Python',sys.version.split()[0])
        for c in ['javac','java','mvn','npm','git','docker']:
            if shutil.which(c):
                r=run([c,'--version'],ROOT)
                print(c,(r.stdout or r.stderr).splitlines()[0])
            else:print(c,'ausente')
        print('Node elegido',node(),run([node(),'-v'],ROOT).stdout.strip())
        return 0
    if act=='importar':
        if not a.id:p.error('Indica el archivo JSON exportado.')
        importar(a.id,ids);print('Progreso importado');return 0
    if a.id:
        if a.id.upper() not in ids:p.error('ID desconocido. Consulta listar.')
        rows=[ids[a.id.upper()]]
    if a.capitulo is not None:rows=[m for m in rows if m['capitulo']==a.capitulo]
    if not rows:p.error('Sin misiones para esa selección')
    if act in ['listar','progreso']:
        data=progreso()['misiones']
        for m in rows:
            d=data.get(m['id'],{})
            print(m['capitulo'],m['id'],m['titulo'],', '.join(k for k,v in d.items() if v is True) or 'pendiente')
        print(sum(bool(data.get(m['id'],{}).get('superada')) for m in rows),'/',len(rows),'verificadas')
        return 0
    if not a.id and not (act in ['verificar','evaluar'] and (a.todo or a.capitulo)):p.error('Indica un ID, por ejemplo M03.')
    fallos=0
    for m in rows:
        k=m['id']
        f=ROOT/m['ruta']
        print('\n◆',k,'·',m['titulo'],flush=True)
        if act=='info':print((f.parent.parent/'README.md').read_text())
        elif act=='pista':print(m['pistas'][a.nivel-1])
        elif act=='solucion':
            print(m['solucion'],m['explicacion'])
            marcar(k,solucion=True)
        elif act=='reiniciar':
            if input('Escribe el ID para respaldar y reiniciar: ').strip()!=k:print('Cancelado');continue
            b=ROOT/'respaldos'/str(time.time_ns())/k
            b.mkdir(parents=True)
            shutil.copy2(f,b/f.name)
            f.write_text(m['inicial'])
            marcar(k,practica=False,superada=False,fallo=False,dominada=False,completa=False)
            print('Copia en',b)
        elif act=='evaluar':
            args,valor=m['pruebas'][-1]
            ok=input('Predice la salida para '+str(args)+' → ').strip()==str(valor)
            print('Correcto' if ok else m['pistas'][0])
            if ok and progreso()['misiones'].get(k,{}).get('superada'):marcar(k,dominada=True)
            fallos+=not ok
        else:
            test=act=='verificar'
            ok=evaluar(m,None if test else custom if custom is not None else m['pruebas'][0][0])
            marcar(k,practica=True,**(dict(fallo=not ok,superada=ok) if test else {}))
            fallos+=not ok
    return int(fallos>0)
if __name__=='__main__':
    try:sys.exit(main(sys.argv[1:]))
    except (ValueError,KeyError,OSError,sp.TimeoutExpired,EOFError) as e:sys.exit('Revisa el archivo o el entorno · '+str(e)+'\nConsulta python3 taller.py diagnostico')
