#!/bin/bash

# Se place toujours dans algos_de_tris/, peu importe d'où on lance
cd "$(dirname "$0")"

echo "=== Compilation ==="
ant compile

echo ""
echo "=== Lancement DemoInteger ==="
ant run-int

echo ""
echo "=== Lancement DemoString ==="
ant run-str

echo ""
echo "=== Génération des graphiques ==="
python3 src/model/visualisation/visualisation_tri.py

echo ""
echo "=== Tout est terminé ! ==="