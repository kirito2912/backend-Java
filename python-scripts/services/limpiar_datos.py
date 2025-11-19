#!/usr/bin/env python3
import sys
import csv

def limpiar(input_path, output_path):
    with open(input_path, newline='', encoding='utf-8') as inf, open(output_path, 'w', newline='', encoding='utf-8') as outf:
        r = csv.reader(inf)
        w = csv.writer(outf)
        for row in r:
            # simple limpieza: strip espacios
            row = [c.strip() for c in row]
            w.writerow(row)

if __name__ == '__main__':
    if len(sys.argv) < 3:
        print('uso: limpiar_datos.py <input.csv> <output.csv>')
        sys.exit(1)
    limpiar(sys.argv[1], sys.argv[2])
