#!/usr/bin/env python3
import sys
import csv
from collections import Counter

def analizar(input_path):
    with open(input_path, newline='', encoding='utf-8') as inf:
        r = csv.DictReader(inf)
        candidatos = Counter()
        total = 0
        for row in r:
            candidatos[row.get('candidato','')] += 1
            total += 1
        print({'total': total, 'por_candidato': dict(candidatos)})

if __name__ == '__main__':
    if len(sys.argv) < 2:
        print('uso: analizar_estadisticas.py <input.csv>')
        sys.exit(1)
    analizar(sys.argv[1])
