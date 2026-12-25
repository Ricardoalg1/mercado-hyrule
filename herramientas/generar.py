"""Genera la edición distribuible a partir del contenido versionado. Conserva cambios del alumno."""
from pathlib import Path
import json, sys, re, shlex, itertools, hashlib
import basicos,avanzados,integrar
sys.path.insert(0,str(Path(__file__).resolve().parents[1]))
from taller import ROOT,VERSION,leer
def write(p,s):
    p.parent.mkdir(parents=True,exist_ok=True)
    p.write_text(s,encoding='utf8')
def dumps(data):return json.dumps(data,ensure_ascii=False,indent=2)
def generar(parcial=False):
    a=leer(ROOT/'herramientas/base.json')
    prev={m['id']:m['inicial'] for m in leer(ROOT/'curso.json')['misiones']} if (ROOT/'curso.json').exists() else {}
    ej=ROOT/'herramientas/ejemplos.json'
    ejemplos=leer(ej) if ej.exists() else {}
    basicos.generar(a)
    avanzados.generar(a)
    if parcial:a=[m for m in a if 'solucion' in m]
    assert len(a)==len({m['id'] for m in a})
    for cap,items in itertools.groupby(sorted(a,key=lambda x:x['capitulo']),lambda x:x['capitulo']):
        grupo=list(items)
        folder=Path('curso')/f'{cap:02}'
        last=None
        lab=''
        if cap in integrar.mapa:
            path,line,goal=integrar.datos(cap)
            cmd='mvn -f aprendiz-hyrule/pom.xml clean verify'
            if cap==7:cmd='npm --prefix aprendiz-hyrule/bazar ci && npm --prefix aprendiz-hyrule/bazar run build'
            if cap in [24,26,*range(30,38)]:cmd='python3 aprendiz-hyrule/iniciar.py y después python3 aprendiz-hyrule/verificar.py'
            lab=f'python3 taller.py integrar {cap} · {goal}. Edita aprendiz-hyrule/{path}, línea {line}. Valida con {cmd}. Compara con proyecto-integrador/{path}.'

        for m in grupo:
            k=m['id']
            assert m.get('solucion') and 'TODO' in m['inicial'] and len(m['pruebas'])>=2 and len(m['pistas'])==3,k
            if lab:m['integracion']=lab
            if k in ejemplos:m['ejemplo']=ejemplos[k]
            arch=m.setdefault('archivo','Main.java')
            base=folder/k
            file=base/'ejercicio'/arch
            m.update(ruta=file.as_posix(),version=VERSION,previo=last,dificultad='Inicial' if cap in (1,2,40,60) else 'Intermedia' if cap<16 or 40<=cap<=63 else 'Avanzada',minutos=10+min(30,len(m['solucion'])//50))
            last=k
            m.setdefault('tema',m['titulo'])
            m.setdefault('porque',m['explicacion'])
            m.setdefault('codigo','')
            if not m.get('pregunta'):
                args,out=m['pruebas'][0]
                opts=list(dict.fromkeys(str(x[1]) for x in m['pruebas']))
                opts=sorted(opts+['Error durante la ejecución'])
                m.update(pregunta='¿Qué resultado cumple el contrato para '+str(args)+'?',opciones=opts,respuesta=opts.index(str(out)))
            run=f'python3 taller.py ejecutar {k}'
            args=shlex.join(list(map(str,m['pruebas'][0][0])))
            m['comandos']=[run,run+' -- '+args,f'python3 taller.py verificar {k}']
            if not (ROOT/file).exists() or (ROOT/file).read_text()==prev.get(k):write(ROOT/file,m['inicial'])
            write(ROOT/base/'solucion'/arch,m['solucion'])
            write(ROOT/base/'pruebas/casos.json',dumps(m['pruebas']))
            pruebas='\n'.join(f'- {x} → {y}' for x,y in m['pruebas'])
            doc=f"""# {k} · {m['titulo']}
{m['region']} · {m['dificultad']} · {m['minutos']} min · {VERSION}

{m['teoria']}

## Ensayo guiado
{m['ejemplo']}

## Encargo
{m['objetivo']}

Abre {file} desde mercado-hyrule. Sustituye el TODO. Guarda antes de ejecutar.
Los argumentos se separan con espacios. Escribe la respuesta en la salida estándar.

~~~sh
{run}
{run} -- {args}
python3 taller.py pista {k} --nivel 1
python3 taller.py verificar {k}
~~~

## Entradas y salidas
{pruebas}

## Comprueba tu razonamiento
{m['pregunta']}

<details><summary>Explicación tras intentarlo</summary>

{m['explicacion']}

[Solución de referencia](solucion/{arch})
</details>
"""
            write(ROOT/base/'README.md',doc)
        inicial,fin=grupo[0],grupo[-1]
        links='\n'.join(f"- [{x['id']} · {x['titulo']}]({x['id']}/README.md)" for x in grupo)
        write(ROOT/folder/'README.md',f"""# {cap} · {inicial['capituloTitulo']} · {inicial['region']}
{links}

## Misión integradora · {fin['titulo']}
{lab}

{fin.get('ampliacion') or fin['objetivo']}
Trabaja en una copia del proyecto-integrador. Conserva un ejemplo del antes y el después. Compara con el módulo correspondiente de la referencia.

## Desafío final
{fin['objetivo']} Añade un caso distinto a pruebas/casos.json de {fin['id']} y predice el resultado antes de ejecutarlo.
[Referencia]({fin['id']}/solucion/{fin['archivo']})

## Evaluación
Ejecuta python3 taller.py verificar --capitulo {cap} y luego python3 taller.py evaluar --capitulo {cap}.
""")
    data=dict(version=VERSION,misiones=sorted(a,key=lambda m:m['capitulo']))
    write(ROOT/'curso.json',dumps(data))
    print(len(a),'misiones',sum(len(m['pruebas']) for m in a),'casos')
if __name__=='__main__':generar('--parcial' in sys.argv)
