#!/bin/bash

# Se placer dans algos_de_tris/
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
echo "=== Lancement de la GUI ==="
ant gui

echo ""
echo "=== Tout est terminé ! ==="