#!/usr/bin/env python3
import sys
import json

def generar(datos_json_path, salida_path):
    with open(datos_json_path, 'r', encoding='utf-8') as f:
        datos = json.load(f)
    # reporte simple: volcar json a archivo
    with open(salida_path, 'w', encoding='utf-8') as out:
        out.write(json.dumps(datos, indent=2))
    print('reporte generado:', salida_path)

if __name__ == '__main__':
    if len(sys.argv) < 3:
        print('uso: generar_reportes.py <datos.json> <salida.txt>')
        sys.exit(1)
    generar(sys.argv[1], sys.argv[2])
