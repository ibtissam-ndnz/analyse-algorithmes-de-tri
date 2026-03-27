import csv
import os
import matplotlib.pyplot as plt
from collections import defaultdict

# ------------------------------
# Configuration
# ------------------------------
BASE_DIR  = os.path.dirname(os.path.abspath(__file__))
ROOT_DIR  = os.path.abspath(os.path.join(BASE_DIR, "../../.."))

CSV_PATH  = os.path.join(ROOT_DIR, "output/results.csv")

i = 1
while os.path.exists(os.path.join(ROOT_DIR, f"output/graphs/{i}")):
    i += 1

GRAPH_DIR = os.path.join(ROOT_DIR, f"output/graphs/{i}")
os.makedirs(GRAPH_DIR, exist_ok=True)

COLORS = {
    "QuickSort":     "#e63946",
    "BubbleSort":    "#457b9d",
    "InsertionSort": "#2a9d8f",
    "SelectionSort": "#f4a261",
    "HeapSort":      "#6a4c93",
    "MergeSort":     "#1982c4",
    "ShellSort":     "#8ac926",
}

PARAM_LABELS = {
    "taille":       "Taille",
    "tauxDesordre": "Taux désordre (%)",
    "pivot":        "Pivot (%)",
    "spread":       "Spread (%)",
}

# ------------------------------
# Chargement du CSV
# Format : algo, taille, tauxDesordre, pivot, spread, temps, comparaisons, acces, assignations
# ------------------------------
data = defaultdict(list)

with open(CSV_PATH, newline="") as f:
    reader = csv.reader(f)
    next(reader)
    for row in reader:
        if len(row) < 9:
            continue
        algo, taille, taux, pivot, spread, temps, comp, acc, assign = row
        data[algo].append({
            "taille":       int(taille),
            "tauxDesordre": float(taux),
            "pivot":        float(pivot),
            "spread":       float(spread),
            "temps":        int(temps),
            "comparaisons": int(comp),
            "acces":        int(acc),
            "assignations": int(assign),
        })

# ------------------------------
# Paramètres d'entrée et de sortie
# ------------------------------
INPUTS = {
    "taille":       "Taille du vecteur (n)",
    "tauxDesordre": "Taux de désordre (%)",
    "pivot":        "Position pivot (%)",
    "spread":       "Spread (%)",
}

OUTPUTS = {
    "temps":        "Temps d'exécution (ms)",
    "comparaisons": "Nombre de comparaisons",
    "acces":        "Nombre d'accès",
    "assignations": "Nombre d'assignations",
}


# ------------------------------
# Construit le sous-titre avec les paramètres qui ne sont PAS sur l'axe X
# ------------------------------
def construire_sous_titre(input_key, all_rows):
    parties = []

    for k in INPUTS:
        if k == input_key:
            continue  # on skip le paramètre qui est déjà sur l'axe X

        # Collecter les valeurs distinctes de ce paramètre
        valeurs = set()
        for row in all_rows:
            valeurs.add(row[k])

        # Convertir en liste triée
        valeurs_triees = sorted(valeurs)

        # Construire la chaine de valeurs (ex: "0, 25, 50, 75, 100")
        valeurs_str = ""
        for v in valeurs_triees:
            if v == int(v):
                valeurs_str += str(int(v))
            else:
                valeurs_str += str(v)
            valeurs_str += ", "
        valeurs_str = valeurs_str[:-2]  # enlève la dernière virgule + espace

        parties.append(PARAM_LABELS[k] + ": " + valeurs_str)

    # Assembler toutes les parties avec " | " entre elles
    sous_titre = "  |  ".join(parties)
    return sous_titre


# ------------------------------
# Fonction générique — courbe input vs output
# ------------------------------
def plot_input_vs_output(input_key, input_label, output_key, output_label):
    plt.figure(figsize=(9, 5))
    has_data = False

    # Toutes les lignes de tous les algos
    all_rows = []
    for rows in data.values():
        for row in rows:
            all_rows.append(row)

    # Sous-titre avec les paramètres fixes
    sous_titre = construire_sous_titre(input_key, all_rows)

    # Tracer une courbe par algo
    for algo in sorted(data.keys()):
        rows = data[algo]

        # Regrouper les valeurs Y par valeur X (pour faire la moyenne)
        grouped = defaultdict(list)
        for row in rows:
            x = row[input_key]
            y = row[output_key]
            grouped[x].append(y)

        if len(grouped) < 2:
            continue

        # Calculer les moyennes
        x_vals = sorted(grouped.keys())
        y_vals = []
        for x in x_vals:
            moyenne = sum(grouped[x]) / len(grouped[x])
            y_vals.append(moyenne)

        color = COLORS.get(algo, None)
        plt.plot(x_vals, y_vals, marker="o", linewidth=2, label=algo, color=color)
        has_data = True

    if not has_data:
        plt.close()
        return

    plt.suptitle(sous_titre, fontsize=8, color="gray", y=0.98)
    plt.title(f"{output_label}\nen fonction de {input_label}", fontsize=12)
    plt.xlabel(input_label, fontsize=11)
    plt.ylabel(output_label, fontsize=11)
    plt.legend(title="Algorithme")
    plt.grid(True, linestyle="--", alpha=0.5)
    plt.tight_layout()

    filename = f"{output_key}_vs_{input_key}.png"
    plt.savefig(os.path.join(GRAPH_DIR, filename), dpi=150)
    plt.close()
    print(f"[OK] {filename}")


# ------------------------------
# Générer toutes les combinaisons entrée x sortie (4x4 = 16 graphes)
# ------------------------------
for input_key, input_label in INPUTS.items():
    for output_key, output_label in OUTPUTS.items():
        plot_input_vs_output(input_key, input_label, output_key, output_label)

print(f"\n 16 graphes enregistrés dans : {GRAPH_DIR}/")

# ------------------------------
# Trace 1 image avec 4 sous-graphes (1 par output), pour 1 input donné
# ------------------------------
def plot_4in1(input_key, input_label):

    fig, axes = plt.subplots(2, 2, figsize=(14, 10))

    # Toutes les lignes de tous les algos
    all_rows = []
    for rows in data.values():
        for row in rows:
            all_rows.append(row)

    # Sous-titre avec les paramètres fixes
    sous_titre = construire_sous_titre(input_key, all_rows)

    # Aplatir le tableau 2x2 en liste [ax0, ax1, ax2, ax3]
    liste_axes = [axes[0][0], axes[0][1], axes[1][0], axes[1][1]]
    liste_outputs = list(OUTPUTS.items())  # [(clé, label), ...]

    for i in range(4):
        output_key   = liste_outputs[i][0]
        output_label = liste_outputs[i][1]
        ax = liste_axes[i]

        for algo in sorted(data.keys()):
            rows = data[algo]

            # Regrouper les valeurs Y par valeur X
            grouped = defaultdict(list)
            for row in rows:
                x = row[input_key]
                y = row[output_key]
                grouped[x].append(y)

            if len(grouped) < 2:
                continue

            # Calculer les moyennes
            x_vals = sorted(grouped.keys())
            y_vals = []
            for x in x_vals:
                moyenne = sum(grouped[x]) / len(grouped[x])
                y_vals.append(moyenne)

            color = COLORS.get(algo, None)
            ax.plot(x_vals, y_vals, marker="o", linewidth=2, label=algo, color=color)

        ax.set_title(output_label, fontsize=11, fontweight="bold")
        ax.set_xlabel(input_label, fontsize=9)
        ax.set_ylabel(output_label, fontsize=9)
        ax.legend(fontsize=8)
        ax.grid(True, linestyle="--", alpha=0.4)

    fig.suptitle(
        "Analyse comparative — en fonction de " + input_label + "\n" + sous_titre,
        fontsize=10, color="gray"
    )
    plt.tight_layout()

    filename = "4in1_" + input_key + ".png"
    plt.savefig(os.path.join(GRAPH_DIR, filename), dpi=150)
    plt.close()
    print("[OK 4-in-1] " + filename)


# ------------------------------
# Générer les 4 images 4-in-1 (1 par input)
# ------------------------------
for input_key, input_label in INPUTS.items():
    plot_4in1(input_key, input_label)

print("\n 4 graphes 4-in-1 enregistrés dans : " + GRAPH_DIR)
