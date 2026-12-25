"""Arranque local del mercado y espera de las seis comprobaciones de salud."""
from pathlib import Path
import os, subprocess, sys, webbrowser
os.chdir(Path(__file__).resolve().parent)
subprocess.run([sys.executable,'preparar.py'],check=True)
subprocess.run(['docker','compose','up','--build','--detach','--wait','--wait-timeout','240'],check=True)
settings=dict(line.split('=',1) for line in Path('.env').read_text().splitlines() if '=' in line)
url='http://127.0.0.1:'+str(int(os.getenv('PUERTO',settings.get('PUERTO','8080'))))+'/tienda/index.html'
print('Abre',url,'y usa LAB_PASSWORD de .env. No compartas el archivo.')
if '--sin-navegador' not in sys.argv:webbrowser.open(url)
