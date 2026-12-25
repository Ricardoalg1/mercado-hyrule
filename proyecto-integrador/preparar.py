import os, secrets
from pathlib import Path
env=Path(__file__).with_name('.env')
if not env.exists():
    with os.fdopen(os.open(env,os.O_WRONLY|os.O_CREAT|os.O_EXCL,0o600),'w') as f:
        for key in ('LAB_PASSWORD','REDIS_PASSWORD','GRAFO_PASSWORD','MONGO_PASSWORD','MONGO_ROOT'):
            print(key+'='+secrets.token_hex(18),file=f)
print('Conserva .env en privado. LAB_PASSWORD es tu contraseña local de práctica.')
if not any(line.startswith('RABBIT_PASSWORD=') for line in env.read_text().splitlines()):
    with env.open('a') as f:
        print('\nRABBIT_PASSWORD='+secrets.token_hex(18),file=f)
