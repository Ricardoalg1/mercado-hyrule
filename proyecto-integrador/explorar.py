"""Prácticas de observación. Solo cambia la relación de prueba o la clave de Tarrey."""
import argparse
import os
from pathlib import Path
import subprocess

os.chdir(Path(__file__).resolve().parent)
parser=argparse.ArgumentParser()
parser.add_argument('paso',choices=['mapa','atajo','restaurar','cache','invalidar','ventas'])
paso=parser.parse_args().paso

def ejecutar(*args):
    subprocess.run(['docker','compose','exec','-T',*args],check=True)

if paso=='ventas':
    ejecutar('mongo','mongosh','feria','--quiet','--eval','''
      db.auth("cajero",process.env.RECIBOS_PASSWORD);
      print("Últimos documentos por orden natural inverso");
      printjson(db.recibos.find({},{_class:0}).sort({$natural:-1}).limit(5).toArray());
      print("Rupias por destino");
      printjson(db.recibos.aggregate([
        {$group:{_id:"$destino", ventas:{$sum:1}, rupias:{$sum:"$total"}}},
        {$sort:{_id:1}}
      ]).toArray());
    ''')
elif paso in ['cache','invalidar']:
    comandos=['GET','TTL'] if paso=='cache' else ['DEL']
    for cmd in comandos:
        print(cmd,'ruta:v1:Tarrey',flush=True)
        ejecutar('redis','sh','-c','REDISCLI_AUTH="$REDIS_PASSWORD" redis-cli "$@"','redis',cmd,'ruta:v1:Tarrey')
else:
    consultas={
        'mapa':'MATCH (a:Parada)-[:CAMINO]->(b) RETURN a.nombre AS desde, b.nombre AS hasta ORDER BY desde, hasta',
        'atajo':"""MATCH (a:Parada {nombre:'Kakariko'}),(b:Parada {nombre:'Tarrey'})
                   MERGE (a)-[c:CAMINO {practica:true}]->(b) RETURN count(c) AS atajos""",
        'restaurar':"""MATCH (:Parada {nombre:'Kakariko'})-[c:CAMINO {practica:true}]->(:Parada {nombre:'Tarrey'})
                       DELETE c RETURN count(*) AS retirados"""
    }
    ejecutar('neo4j','sh','-c','export NEO4J_USERNAME=neo4j NEO4J_PASSWORD="${NEO4J_AUTH#*/}"; exec cypher-shell --format plain "$1"','grafo',consultas[paso])
