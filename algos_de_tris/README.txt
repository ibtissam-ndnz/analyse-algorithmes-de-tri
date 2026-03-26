GROUPE TB 3B
Projet Analyse comparative des algos de tris fait par Ibtissam Zinedine, Zakiath TOKOUROU, Jean Akakpovi et Jody-Ange Agbohouto

pour lancer le script (toujours en cours): 
    -> ./dist/launch.sh

# Se placer dans algos_de_tris/
cd /algos_de_tris

# Lancer DemoInteger (entiers)
ant run-int

# Lancer DemoString (chaînes)
ant run-str

# Nettoyer + lancer la GUI
ant clean && ant gui

# Juste compiler
ant compile

# Nettoyer
ant clean
