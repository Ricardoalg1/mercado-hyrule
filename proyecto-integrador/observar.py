"""Lecturas del taller. No imprime pases, cabeceras privadas ni credenciales."""
from pathlib import Path
import argparse, os, subprocess
from urllib.request import urlopen
from urllib.error import HTTPError
os.chdir(Path(__file__).resolve().parent)
parser=argparse.ArgumentParser()
parser.add_argument('parte',choices=['puerta','tema','grupo','cola'])
parte=parser.parse_args().parte
def ejecutar(servicio,*args):
    subprocess.run(['docker','compose','exec','-T',servicio,*args],check=True,timeout=45)
if parte=='puerta':
    config=dict(line.split('=',1) for line in Path('.env').read_text().splitlines() if '=' in line)
    base='http://127.0.0.1:'+str(int(os.getenv('PUERTO',config.get('PUERTO','8080'))))
    for path in ['/tienda/index.html','/productos','/actuator/health','/listo']:
        try:respuesta=urlopen(base+path,timeout=10)
        except HTTPError as e:respuesta=e
        with respuesta:
            print(path,respuesta.status,respuesta.headers.get('X-Hyrule-Gateway','sin ruta'))
elif parte=='cola':
    ejecutar('rabbit','rabbitmqctl','list_queues','name','durable','consumers','messages_ready','messages_unacknowledged')
else:
    cli=['--bootstrap-server','kafka:9092','--describe']
    if parte=='tema':
        ejecutar('kafka','/opt/kafka/bin/kafka-topics.sh',*cli,'--topic','ventas.v1')
    else:
        ejecutar('kafka','/opt/kafka/bin/kafka-consumer-groups.sh',*cli,'--group','despachos-v1')
