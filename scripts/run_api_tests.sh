#!/usr/bin/env bash
set -euo pipefail

BASE=http://localhost:8080

echo "1) Registrar usuario de prueba"
curl -s -X POST "$BASE/api/auth/registro" -H "Content-Type: application/json" -d '{"username":"tester","password":"testpass","rol":"USER","dni":"11111111"}' | python3 -m json.tool || true

echo -e "\n2) Login (espera token simulado)"
curl -s -X POST "$BASE/api/auth/login" -H "Content-Type: application/json" -d '{"username":"tester","password":"testpass"}' | python3 -m json.tool || true

echo -e "\n3) Crear 3 votos de prueba"
curl -s -X POST "$BASE/api/votacion/votar" -H "Content-Type: application/json" -d '{"dniVotante":"12345678","candidato":"Candidato A","metadata":"meta1"}' | python3 -m json.tool || true
curl -s -X POST "$BASE/api/votacion/votar" -H "Content-Type: application/json" -d '{"dniVotante":"87654321","candidato":"Candidato B","metadata":"meta2"}' | python3 -m json.tool || true
curl -s -X POST "$BASE/api/votacion/votar" -H "Content-Type: application/json" -d '{"dniVotante":"22222222","candidato":"Candidato A","metadata":"meta3"}' | python3 -m json.tool || true

echo -e "\n4) Generar exportación (rango amplio)"
GENERAR_RESP=$(curl -s -X POST "$BASE/api/export/generar" -H "Content-Type: application/json" -d '{"fechaInicio":"2020-01-01","fechaFin":"2030-12-31","formato":"csv","incluirMetadata":true}')
echo "$GENERAR_RESP" | python3 -m json.tool || true

EXPORT_ID=$(printf '%s' "$GENERAR_RESP" | python3 -c "import sys,json; print(json.load(sys.stdin)['data']['id'])")
echo "Export ID: $EXPORT_ID"

echo -e "\n5) Listar historial"
curl -s "$BASE/api/export/historial" | python3 -m json.tool || true

echo -e "\n6) Descargar archivo CSV (si existe)"
curl -s -o /tmp/export_${EXPORT_ID}.csv "$BASE/api/export/descargar/${EXPORT_ID}"
echo "Archivo guardado en /tmp/export_${EXPORT_ID}.csv (size: $(wc -c < /tmp/export_${EXPORT_ID}.csv) bytes)"

echo -e "\n7) Procesar export con script Python"
curl -s -X POST "$BASE/api/export/procesar/${EXPORT_ID}?script=procesar_datos_exportados.py" | python3 -m json.tool || true

echo -e "\n8) Ver directorio de exports python-scripts/exports"
ls -l python-scripts/exports || true

echo -e "\nPruebas completadas."
