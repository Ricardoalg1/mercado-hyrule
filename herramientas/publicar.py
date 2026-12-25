from pathlib import Path
import json,sys,zipfile
sys.path.insert(0,str(Path(__file__).resolve().parents[1]))
from taller import ROOT, VERSION, catalogo
web=Path(sys.argv[1]).resolve()
rows=catalogo()
assert len({x['id'] for x in rows})==len(rows)
assert {x['id'] for x in json.loads((ROOT/'herramientas/base.json').read_text())}<=set(x['id'] for x in rows) or '--parcial' in sys.argv
(web/'curso49.js').write_text('window.Curso49='+json.dumps(dict(version=VERSION,misiones=rows),ensure_ascii=False)+';\n')
zipname=web/f'mercado-hyrule-{VERSION}.zip'
with zipfile.ZipFile(zipname,'w',zipfile.ZIP_DEFLATED) as z:
    for p in sorted(ROOT.rglob('*')):
        rel=p.relative_to(ROOT)
        if any(x in {'.env','.git','.taller','dist','node_modules','target','__pycache__','respaldos','.angular','.DS_Store','.vscode','aprendiz-hyrule','progreso.json'} for x in rel.parts):continue
        if not p.is_file() or p.is_symlink():continue
        if p.name not in {'.dockerignore','.gitignore','Dockerfile','Dockerfile.servicio'} and p.suffix not in {'.md','.java','.py','.json','.ts','.css','.html','.xml','.js','.cjs','.properties','.yaml'}:raise ValueError(rel)
        z.write(p,'mercado-hyrule/'+rel.as_posix())
    for path in ['bazar/public/','proyecto-integrador/bazar/public/']:z.writestr('mercado-hyrule/'+path,b'')
with zipfile.ZipFile(zipname) as z:
    assert not z.testzip()
    for m in rows:assert z.read('mercado-hyrule/'+m['ruta']).decode()==m['inicial']
    print(len(z.namelist()),'archivos',zipname.stat().st_size,'bytes')
