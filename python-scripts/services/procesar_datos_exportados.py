#!/usr/bin/env python3
import sys
import os
import subprocess

def main(csv_path):
    # ruta del script de limpieza y salida intermedia
    base = os.path.dirname(__file__)
    limpio = os.path.join(base, '..', 'exports', 'tmp_limpio.csv')
    # ejecutar limpieza
    subprocess.check_call(['python3', os.path.join(base, 'limpiar_datos.py'), csv_path, limpio])
    # analizar estadísticas
    out = subprocess.check_output(['python3', os.path.join(base, 'analizar_estadisticas.py'), limpio], text=True)
    # guardar resultados JSON
    results_path = os.path.join(base, '..', 'exports', os.path.basename(csv_path) + '.results.json')
    with open(results_path, 'w', encoding='utf-8') as f:
        f.write(out)
    print('Procesamiento completo. Resultados en:', results_path)

if __name__ == '__main__':
    if len(sys.argv) < 2:
        print('uso: procesar_datos_exportados.py <export.csv>')
        sys.exit(1)
    main(sys.argv[1])
